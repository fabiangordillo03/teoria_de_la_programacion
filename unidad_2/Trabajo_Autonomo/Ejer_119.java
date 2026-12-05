import java.util.Scanner;

public class Ejer_119 {
    
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        //declaracion de datos
        int CONT_REG = 12;
        int cant_participantes, i, j, cant_reg_si, cant_reg_no = 0; //i == contador de participantes y j == contador de registros
        float progreso, total_procesado, promedio, val_mayor, val_menor = 0.0f; 
        char respuesta = 's';
        //entrada
        do {
            total_procesado = 0.0f;
		    cant_reg_si = 0;
		    cant_reg_no = 0;
		    val_mayor = 0.0f;
		    val_menor = 101;
            System.out.println("ingrese la cantidad de participantes: ");
            cant_participantes = sn.nextInt();
            //proceso
            for (i = 1; i <= cant_participantes; i++) {
                System.out.println("procesando participante: "+i);
                for (j = 1; j <= CONT_REG; j++){
                    System.out.println("ingrese el progreso: " + j);
                    progreso = sn.nextFloat();
                    while ((progreso < 0) || progreso > 100 ) {
                        cant_reg_no = cant_reg_no + 1;
				        System.out.println("ERROR, el progreso no está dentro del rango");
                        System.out.println("ingrese el progreso: " + j);
                        progreso = sn.nextFloat();
                    }
                    cant_reg_si += 1;
                    total_procesado = total_procesado + progreso;
                    if (progreso > val_mayor){
                        val_mayor = progreso;
                    }
                    if (progreso < val_menor){
                        val_menor = progreso;
                    }
                    if (progreso > 50) {
                        System.out.println("progreso alto\n");
                    } else {
                        System.out.println("progreso normal\n");
                    }
                }
            }
            if (cant_reg_si > 0) {
                promedio = total_procesado / cant_reg_si;
            } else {
                promedio = 0;
            }
            //salida
            System.out.println("---------------------------------");
            System.out.println("-----INFORME DE EVALUACIONES-----");
	        System.out.println("el total procesado es: " + total_procesado + " puntos");
	        System.out.println("registros validos: "+ cant_reg_si);
	        System.out.println("registros rechazados: " + cant_reg_no);
	        System.out.println("el promedio de los progresos calculados es: " + promedio+ " puntos");
	        System.out.println ("el valor mayor registrado es: " + val_mayor+ " puntos");
	        System.out.println ("el valor menor registrado es: " + val_menor+ " puntos");
// se evalua la clasificación con 600 porque al haber 12 registros de hasta 100 puntos su máximo es 1200 y desde su mitad se dividen entre alto y bajo	        
            if (total_procesado > 600){ 
                System.out.println ("clasificación final: Alta");
            } else if (total_procesado == 600) {
                System.out.println ("clasificación final: Media");
            } else if (total_procesado < 600){
		        System.out.println("clasificación final: Baja");
            } 
	        System.out.println ("¿desea procesar otro informe? (s: “SI”, n: “NO”)");
            respuesta = sn.next().charAt(0);
        } while (respuesta == 's' || respuesta == 'S' );
        sn.close();
} 
}