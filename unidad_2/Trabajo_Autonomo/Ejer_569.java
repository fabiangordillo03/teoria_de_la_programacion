import java.util.Scanner;

public class Ejer_569 {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        //declaracion de datos
        int CONT_REG = 12;
        int cant_grup = 0, val_grup = 0, no_val_grup = 0, val_gen =0, no_val_gen = 0, cont_especial=0, mejor_grupo=0, i=0, j = 0;
        float nivel_alcanzado=0.0f, total_grup=0.0f, promedio_grup=0.0f, max_grup=0.0f, total_general=0.0f, promedio_gen = 0.0f; 
        float max_gen=0.0f, max_total_grup=0.0f, porc_validos=0.0f, porc_rechazados=0.0f; 
        float min_grup = 101.0f;
        float min_gen = 101.0f;
        int opcion = 0;
        int informe_listo = 0;
        char respuesta = 's';
        //entrada
        do {
            System.out.println("pulsar 1: procesar grupos");
            System.out.println("pulsar 2: consultar último informe");
            opcion = sn.nextInt();
            if (opcion == 1) {
                informe_listo = 1;
                System.out.println("ingrese la cantidad de grupos");
                cant_grup = sn.nextInt();
                cont_especial = 0;
                for (i =1; i <= cant_grup; i++){
                    val_grup = 0; no_val_grup = 0;
                    total_grup = 0.0f; promedio_grup = 0.0f; max_grup = 0.0f;
                    min_grup = 101;
                    System.out.println("proceso del grupo: " +i);
                    for (j = 1; j <= CONT_REG; j++) {
                        System.out.println("ingrese el nivel alcanzado del registro: " +j);
                        nivel_alcanzado = sn.nextFloat();
                        while ((nivel_alcanzado < 0) || (nivel_alcanzado > 100)){
                            no_val_grup = no_val_grup + 1;
				            no_val_gen = no_val_gen + 1;
                            System.out.println("ERROR, la cantidad del nivel alcanzado esta fuera del rango");
                            System.out.println("ingrese el nivel alcanzado del registro: " +j);
                            nivel_alcanzado = sn.nextFloat();
                        }
                        val_grup = val_grup + 1;
				        val_gen = val_gen + 1;
				        total_grup = total_grup + nivel_alcanzado;
				        total_general = total_general + nivel_alcanzado;
                        if (nivel_alcanzado > max_grup){
					        max_grup = nivel_alcanzado;
                        }
                        if (nivel_alcanzado > max_gen) {
					        max_gen = nivel_alcanzado;
                        }
				        if (nivel_alcanzado < min_grup){
					        min_grup = nivel_alcanzado;
                        }
                        if (nivel_alcanzado < min_gen) {
					        min_gen = nivel_alcanzado;
                        }
				        if (nivel_alcanzado > 50){
					        cont_especial = cont_especial + 1;
                            System.out.println("clasificación del puntaje alcanzado: Alta");
                        } else if (nivel_alcanzado == 50){
                            System.out.println("clasificación del puntaje alcanzado: Normal");
                        } else if (nivel_alcanzado < 50){
                            System.out.println("clasificación del puntaje alcanzado: Baja");
                        }
                    }
                    if (total_grup > max_total_grup) {
                        max_total_grup = total_grup;
			            mejor_grupo = i;
                    }
                    if (val_grup > 0) {
                        promedio_grup = total_grup / val_grup;
                    } else {
                        promedio_grup = 0.0f;
                    }
                    System.out.println("----------------------------------------");
                    System.out.println("-----INFORME PARCIAL DE APRENDIZAJE-----");
	                System.out.println("el total procesado del aprendizaje en el grupo es: "+total_grup +" puntos");
	                System.out.println("registros validos del grupo: "+ val_grup);
	                System.out.println("registros rechazados del grupo: " + no_val_grup);
	                System.out.println("el promedio de puntaje es: " +promedio_grup+ " puntos");
	                System.out.println ("el valor mayor registrado es: " + max_grup + " puntos");
	                System.out.println ("el valor menor registrado es: " + min_grup+ " puntos");
// se evalúa la clasificación con 600 porque al haber 12 registros de hasta 100 productos su máximo es 1200 y desde su mitad se dividen entre alto y bajo	        
                    if (total_grup > 600){ 
                        System.out.println ("clasificación final: Alta");
                    } else if (total_grup == 600) {
                        System.out.println ("clasificación final: Media");
                    } else if (total_grup < 600){
		                System.out.println("clasificación final: Baja");
                    }
                }
                if (val_gen > 0){
                    promedio_gen = total_general / val_gen;
                } else {
                    promedio_gen = 0.0f;
                }
                if ((val_gen + no_val_gen) > 0){
                    porc_validos = (float) val_gen / (val_gen + no_val_gen) * 100.0f;
	                porc_rechazados = (float) no_val_gen / (val_gen + no_val_gen) * 100.0f;}
                System.out.println("----------------------------------------");
                System.out.println("-----INFORME GENERAL DE APRENDIZAJE-----");
	            System.out.println("el total procesado de puntaje es:  "+total_general +" puntos");
                System.out.println("el grupo con mayor puntaje fue " +mejor_grupo+ " con " +max_total_grup+" puntos");
	            System.out.println("registros validos del grupo: "+ val_gen+ " y representa el "+porc_validos+ "%");
	            System.out.println("registros rechazados del grupo: " + no_val_gen+ " y representa el "+porc_rechazados+ "%");
	            System.out.println("el promedio de puntaje es: " +promedio_gen+ " puntos");
	            System.out.println ("el valor mayor registrado es: " + max_gen + " puntos");
	            System.out.println ("el valor menor registrado es: " + min_gen+ " puntos");
                System.out.println("registros con condición especial (mayores a 50): " + cont_especial);
// se evalúa la clasificación general con promedio_gen tomando 50 como punto medio del rango de 0 a 100 	        
                if (promedio_gen > 50){ 
                    System.out.println ("clasificación final: Alta");
                } else if (promedio_gen == 50) {
                    System.out.println ("clasificación final: Media");
                } else if (promedio_gen < 50){
		            System.out.println("clasificación final: Baja");
                }
            System.out.println("¿desea hacer otro informe? (s: “SI”, n: “NO”)");
            respuesta = sn.next().charAt(0);
            }
            if (opcion == 2){
                if (informe_listo == 1){
                    System.out.println("----------------------------------------");
                    System.out.println("-----INFORME GENERAL DE APRENDIZAJE-----");
	                System.out.println("el total procesado de puntaje es:  "+total_general +" puntos");
                    System.out.println("el grupo con mayor puntaje fue " +mejor_grupo+ " con " +max_total_grup+" puntos");
	                System.out.println("registros validos del grupo: "+ val_gen+ " y representa el "+porc_validos+ "%");
	                System.out.println("registros rechazados del grupo: " + no_val_gen+ " y representa el "+porc_rechazados+ "%");
	                System.out.println("el promedio de puntaje es: " +promedio_gen+ " puntos");
	                System.out.println ("el valor mayor registrado es: " + max_gen + " puntos");
	                System.out.println ("el valor menor registrado es: " + min_gen+ " puntos");
                    System.out.println("registros con condición especial (mayores a 50): " + cont_especial);
                    if (promedio_gen > 50){ 
                        System.out.println ("clasificación final: Alta");
                    } else if (promedio_gen == 50) {
                        System.out.println ("clasificación final: Media");
                    } else if (promedio_gen < 50){
		                System.out.println("clasificación final: Baja");
                    }
                } else{
                    System.out.println("no hay ningun informe procesado");
                }
            }
        } while (respuesta == 's' || respuesta == 'S');
        sn.close();
    }
}