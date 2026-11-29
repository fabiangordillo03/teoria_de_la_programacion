import java.util.Scanner;

public class Ejer_121 {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        //declaracion de datos
        int CONT_REG = 15;
        int cant_estudiantes, i, j, regis_val, regis_no_val = 0; //i == contador de estudiantes y j == contador de registros
        float promedio, cant_promedio, total_procesado, val_mayor, val_menor = 0.0f; 
        char respuesta = 's';
        //entrada
        do {
            total_procesado = 0.0f;
		    regis_val = 0;
		    regis_no_val  = 0;
		    val_mayor = 0.0f;
		    val_menor = 101;
            System.out.println("ingrese la cantidad de estudiantes: ");
            cant_estudiantes = sn.nextInt();
            //proceso
            for (i = 1; i <= cant_estudiantes; i++) {
                System.out.println("proceso del estudiante: "+i);
                for (j = 1; j <= CONT_REG; j++){
                    System.out.println("ingrese el promedio del registro: " + j);
                    cant_promedio = sn.nextFloat();
                    while ((cant_promedio < 0) || cant_promedio > 100 ) {
                        regis_no_val  = regis_no_val  + 1;
				        System.out.println("ERROR, el promedio no está dentro del rango");
                        System.out.println("ingrese el promedio del registro: " + j);
                        cant_promedio = sn.nextFloat();
                    }
                    regis_val += 1;
                    total_procesado = total_procesado + cant_promedio;
                    if (cant_promedio > val_mayor){
                        val_mayor = cant_promedio;
                    }
                    if (cant_promedio < val_menor){
                        val_menor = cant_promedio;
                    }
                    if (cant_promedio > 50) {
                        System.out.println("clasificación de nota: Alta\n");
                    } else {
                        System.out.println("clasificación de nota: Normal\n");
                    }
                }
            }
            if (regis_val > 0) {
                promedio = total_procesado / regis_val;
            } else {
                promedio = 0;
            }
            //salida
            System.out.println("-----------------------------------");
            System.out.println("-----INFORME DE CALIFICACIONES-----");
	        System.out.println("el total procesado es: " + total_procesado + " puntos");
	        System.out.println("registros validos: "+ regis_val);
	        System.out.println("registros rechazados: " + regis_no_val );
	        System.out.println("el promedio de las notas ingresadas es: " + promedio+ " puntos");
	        System.out.println ("el valor mayor registrado es: " + val_mayor+ " puntos");
	        System.out.println ("el valor menor registrado es: " + val_menor+ " puntos");
// se evalúa la clasificación con 750 porque al haber 15 registros de hasta 100 puntos su máximo es 1500 y desde su mitad se dividen entre alto y bajo	        
            if (total_procesado > 750){ 
                System.out.println ("clasificación final: Alta");
            } else if (total_procesado == 750) {
                System.out.println ("clasificación final: Media");
            } else if (total_procesado < 750){
		        System.out.println("clasificación final: Baja");
            } 
	        System.out.println ("¿desea procesar otro informe? (s: “SI”, n: “NO”)");
            respuesta = sn.next().charAt(0);
        } while (respuesta == 's' || respuesta == 'S' );
        sn.close();
} 
}
