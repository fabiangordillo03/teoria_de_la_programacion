import java.util.Scanner;

public class Ejer_126 {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        //declaracion de datos
        int CONT_REG = 15;
        int cant_conductores, i, j, regis_val, regis_no_val = 0; //i == contador de estudiantes y j == contador de registros
        float promedio, distancia_recorrida, total_procesado, val_mayor, val_menor = 0.0f; 
        char respuesta = 's';
        //entrada
        do {
            total_procesado = 0;
		    regis_val = 0;
		    regis_no_val = 0;
		    val_mayor = 0.0f;
		    val_menor = 501;
            System.out.println("ingrese la cantidad de conductores: ");
            cant_conductores = sn.nextInt();
            //proceso
            for (i = 1; i <= cant_conductores; i++) {
                System.out.println("proceso del conductor: "+i);
                for (j = 1; j <= CONT_REG; j++){
                    System.out.println("ingrese la distancia del registro: " + j);
                    distancia_recorrida = sn.nextFloat();
                    while ((distancia_recorrida < 1) || distancia_recorrida > 500 ) {
                        regis_no_val = regis_no_val + 1;
				        System.out.println("ERROR, la cantidad de productos no está dentro del rango");
                        System.out.println("ingrese la distancia del registro: " + j);
                        distancia_recorrida = sn.nextFloat();
                    }
                    regis_val += 1;
                    total_procesado = total_procesado + distancia_recorrida;
                    if (distancia_recorrida > val_mayor){
                        val_mayor = distancia_recorrida;
                    }
                    if (distancia_recorrida < val_menor){
                        val_menor = distancia_recorrida;
                    }
                    if (distancia_recorrida > 250) {
                        System.out.println("clasificación de distancia: Alta\n");
                    } else {
                        System.out.println("clasificación de distancia: Normal\n");
                    }
                }
            }
            if (regis_val > 0) {
                promedio = total_procesado / regis_val;
            } else {
                promedio = 0;
            }
            //salida
            System.out.println("---------------------------");
            System.out.println("-----INFORME DE VIAJES-----");
	        System.out.println("el total procesado es: " + total_procesado + " km");
	        System.out.println("registros validos: "+ regis_val);
	        System.out.println("registros rechazados: " + regis_no_val);
	        System.out.println("el promedio de las distancias registradas es: " + promedio+ " km");
	        System.out.println ("el valor mayor registrado es: " + val_mayor+ " km");
	        System.out.println ("el valor menor registrado es: " + val_menor+ " km");
// se evalúa la clasificación con 3750 porque al haber 15 registros de hasta 500 productos su máximo es 7500 y desde su mitad se dividen entre alto y bajo	        
            if (total_procesado > 3750){ 
                System.out.println ("clasificación final: Alta");
            } else if (total_procesado == 3750) {
                System.out.println ("clasificación final: Media");
            } else if (total_procesado < 3750){
		        System.out.println("clasificación final: Baja");
            } 
	        System.out.println ("¿desea procesar otro informe? (s: “SI”, n: “NO”)");
            respuesta = sn.next().charAt(0);
        } while (respuesta == 's' || respuesta == 'S' );
        sn.close();
    }
}
