import java.util.Scanner;

public class Ejer_127 {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        //declaracion de datos
        int CONT_REG = 15;
        int cant_lectores, i, j, libros_prestados, total_procesado, regis_val, regis_no_val = 0; //i == contador de estudiantes y j == contador de registros
        float promedio, val_mayor, val_menor = 0.0f; 
        char respuesta = 's';
        //entrada
        do {
            total_procesado = 0;
		    regis_val = 0;
		    regis_no_val = 0;
		    val_mayor = 0.0f;
		    val_menor = 31;
            System.out.println("ingrese la cantidad de lectores: ");
            cant_lectores = sn.nextInt();
            //proceso
            for (i = 1; i <= cant_lectores; i++) {
                System.out.println("proceso del lector: "+i);
                for (j = 1; j <= CONT_REG; j++){
                    System.out.println("ingrese la cantidad de libros prestados del registro: " + j);
                    libros_prestados = sn.nextInt();
                    while ((libros_prestados < 0) || libros_prestados > 30 ) {
                        regis_no_val = regis_no_val + 1;
				        System.out.println("ERROR, la cantidad de libros prestados no está dentro del rango");
                        System.out.println("ingrese la cantidad de libros prestados del registro: " + j);
                        libros_prestados = sn.nextInt();
                    }
                    regis_val += 1;
                    total_procesado = total_procesado + libros_prestados;
                    if (libros_prestados > val_mayor){
                        val_mayor = libros_prestados;
                    }
                    if (libros_prestados < val_menor){
                        val_menor = libros_prestados;
                    }
                    if (libros_prestados > 250) {
                        System.out.println("clasificación de libros prestados: Alta\n");
                    } else {
                        System.out.println("clasificación de libros prestados: Normal\n");
                    }
                }
            }
            if (regis_val > 0) {
                promedio = total_procesado / regis_val;
            } else {
                promedio = 0;
            }
            //salida
            System.out.println("-------------------------------------");
            System.out.println("-----INFORME DE LIBROS PRESTADOS-----");
	        System.out.println("el total procesado es: " + total_procesado + " libros");
	        System.out.println("registros validos: "+ regis_val);
	        System.out.println("registros rechazados: " + regis_no_val);
	        System.out.println("el promedio de libros prestados registrados es: " + promedio+ " libros");
	        System.out.println ("el valor mayor registrado es: " + val_mayor+ " libros");
	        System.out.println ("el valor menor registrado es: " + val_menor+ " libros");
// se evalúa la clasificación con 225 porque al haber 15 registros de hasta 30 productos su máximo es 450 y desde su mitad se dividen entre alto y bajo	        
            if (total_procesado > 225){ 
                System.out.println ("clasificación final: Alta");
            } else if (total_procesado == 225) {
                System.out.println ("clasificación final: Media");
            } else if (total_procesado < 225){
		        System.out.println("clasificación final: Baja");
            } 
	        System.out.println ("¿desea procesar otro informe? (s: “SI”, n: “NO”)");
            respuesta = sn.next().charAt(0);
        } while (respuesta == 's' || respuesta == 'S' );
        sn.close();
    }
}
