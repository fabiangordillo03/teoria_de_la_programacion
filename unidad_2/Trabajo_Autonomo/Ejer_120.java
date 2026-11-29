import java.util.Scanner;

public class Ejer_120 {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        //declaracion de datos
        int CONT_REG = 12;
        int cant_repartidores, cant_entregas, i, j, regis_val, regis_no_val = 0; //i == contador de repartidores y j == contador de registros
        float promedio, total_procesado, val_mayor, val_menor = 0.0f; 
        char respuesta = 's';
        //entrada
        do {
            total_procesado = 0.0f;
		    regis_val = 0;
		    regis_no_val = 0;
		    val_mayor = 0.0f;
		    val_menor = 501;
            System.out.println("ingrese la cantidad de repartidores: ");
            cant_repartidores = sn.nextInt();
            //proceso
            for (i = 1; i <= cant_repartidores; i++) {
                System.out.println("proceso del repartidor: "+i);
                for (j = 1; j <= CONT_REG; j++){
                    System.out.println("ingrese la cantidad de entregas del registro:" + j);
                    cant_entregas = sn.nextInt();
                    while ((cant_entregas < 0) || cant_entregas > 500 ) {
                        regis_no_val = regis_no_val + 1;
				        System.out.println("ERROR, la cantidad de entregas no está dentro del rango");
                        System.out.println("ingrese la cantidad de entregas del registro: " + j);
                        cant_entregas = sn.nextInt();
                    }
                    regis_val += 1;
                    total_procesado = total_procesado + cant_entregas;
                    if (cant_entregas > val_mayor){
                        val_mayor = cant_entregas;
                    }
                    if (cant_entregas < val_menor){
                        val_menor = cant_entregas;
                    }
                    if (cant_entregas > 250) {
                        System.out.println("clasificación de entregas: Alta\n");
                    } else {
                        System.out.println("clasificación de entregas: Normal\n");
                    }
                }
            }
            if (regis_val > 0) {
                promedio = total_procesado / regis_val;
            } else {
                promedio = 0;
            }
            //salida
            System.out.println("-----------------------------");
            System.out.println("-----INFORME DE ENTREGAS-----");
	        System.out.println("el total procesado de entregas es: " + total_procesado + " paquetes");
	        System.out.println("registros validos: "+ regis_val);
	        System.out.println("registros rechazados: " + regis_no_val);
	        System.out.println("el promedio de los paquetes entregados es: " + promedio+ " paquetes");
	        System.out.println ("el valor mayor registrado es: " + val_mayor+ " paquetes");
	        System.out.println ("el valor menor registrado es: " + val_menor+ " paquetes");
// se evalúa la clasificación con 3000 porque al haber 12 registros de hasta 500 puntos su máximo es 6000 y desde su mitad se dividen entre alto y bajo	        
            if (total_procesado > 3000){ 
                System.out.println ("clasificación final: Alta");
            } else if (total_procesado == 3000) {
                System.out.println ("clasificación final: Media");
            } else if (total_procesado < 3000){
		        System.out.println("clasificación final: Baja");
            } 
	        System.out.println ("¿desea procesar otro informe? (s: “SI”, n: “NO”)");
            respuesta = sn.next().charAt(0);
        } while (respuesta == 's' || respuesta == 'S' );
        sn.close();
} 
}

