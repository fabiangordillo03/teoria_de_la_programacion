import java.util.Scanner;

public class Ejer_125 {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        //declaracion de datos
        int CONT_REG = 15;
        int cant_operarios, produccion, total_procesado, i, j, regis_val, regis_no_val = 0; //i == contador de estudiantes y j == contador de registros
        float promedio, val_mayor, val_menor = 0.0f; 
        char respuesta = 's';
        //entrada
        do {
            total_procesado = 0;
		    regis_val = 0;
		    regis_no_val = 0;
		    val_mayor = 0.0f;
		    val_menor = 2001;
            System.out.println("ingrese la cantidad de operarios: ");
            cant_operarios = sn.nextInt();
            //proceso
            for (i = 1; i <= cant_operarios; i++) {
                System.out.println("proceso del operario: "+i);
                for (j = 1; j <= CONT_REG; j++){
                    System.out.println("ingrese la produccion del registro: " + j);
                    produccion = sn.nextInt();
                    while ((produccion < 10) || produccion > 2000 ) {
                        regis_no_val = regis_no_val + 1;
				        System.out.println("ERROR, la cantidad de productos no está dentro del rango");
                        System.out.println("ingrese la produccion del registro: " + j);
                        produccion = sn.nextInt();
                    }
                    regis_val += 1;
                    total_procesado = total_procesado + produccion;
                    if (produccion > val_mayor){
                        val_mayor = produccion;
                    }
                    if (produccion < val_menor){
                        val_menor = produccion;
                    }
                    if (produccion > 1000) {
                        System.out.println("clasificación de produccion: Alta\n");
                    } else {
                        System.out.println("clasificación de produccion: Normal\n");
                    }
                }
            }
            if (regis_val > 0) {
                promedio = total_procesado / regis_val;
            } else {
                promedio = 0;
            }
            //salida
            System.out.println("------------------------------------------");
            System.out.println("-----INFORME DE PRODUCCION INDUSTRIAL-----");
	        System.out.println("el total procesado es: " + total_procesado + " unidades");
	        System.out.println("registros validos: "+ regis_val);
	        System.out.println("registros rechazados: " + regis_no_val);
	        System.out.println("el promedio de produccion registrado es: " + promedio+ " unidades");
	        System.out.println ("el valor mayor registrado es: " + val_mayor+ " unidades");
	        System.out.println ("el valor menor registrado es: " + val_menor+ " unidades");
// se evalúa la clasificación con 15000 porque al haber 15 registros de hasta 2000 productos su máximo es 30000 y desde su mitad se dividen entre alto y bajo	        
            if (total_procesado > 15000){ 
                System.out.println ("clasificación final: Alta");
            } else if (total_procesado == 15000) {
                System.out.println ("clasificación final: Media");
            } else if (total_procesado < 15000){
		        System.out.println("clasificación final: Baja");
            } 
	        System.out.println ("¿desea procesar otro informe? (s: “SI”, n: “NO”)");
            respuesta = sn.next().charAt(0);
        } while (respuesta == 's' || respuesta == 'S' );
        sn.close();
    }
}
