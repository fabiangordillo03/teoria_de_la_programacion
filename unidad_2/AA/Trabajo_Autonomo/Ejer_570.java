import java.util.Scanner;

public class Ejer_570 {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        //declaracion de datos
        int CONT_REG = 12;
        int cant_grup = 0, val_grup = 0, no_val_grup = 0, val_gen =0, no_val_gen = 0, cont_especial=0, mejor_grupo=0, i=0, j = 0, entregas=0;
        float total_grup=0.0f, promedio_grup=0.0f, max_grup=0.0f, total_general=0.0f, promedio_gen = 0.0f; 
        float max_gen=0.0f, max_total_grup=0.0f, porc_validos=0.0f, porc_rechazados=0.0f; 
        float min_grup = 501.0f;
        float min_gen = 501.0f;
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
                    min_grup = 501;
                    System.out.println("proceso del grupo: " +i);
                    for (j = 1; j <= CONT_REG; j++) {
                        System.out.println("ingrese las entregas del registro: " +j);
                        entregas = sn.nextInt();
                        while ((entregas < 0) || (entregas > 500)){
                            no_val_grup = no_val_grup + 1;
				            no_val_gen = no_val_gen + 1;
                            System.out.println("ERROR, la cantidad del nivel alcanzado esta fuera del rango");
                            System.out.println("ingrese las entregas del registro: " +j);
                            entregas = sn.nextInt();
                        }
                        val_grup = val_grup + 1;
				        val_gen = val_gen + 1;
				        total_grup = total_grup + entregas;
				        total_general = total_general + entregas;
                        if (entregas > max_grup){
					        max_grup = entregas;
                        }
                        if (entregas > max_gen) {
					        max_gen = entregas;
                        }
				        if (entregas < min_grup){
					        min_grup = entregas;
                        }
                        if (entregas < min_gen) {
					        min_gen = entregas;
                        }
				        if (entregas > 250){
					        cont_especial = cont_especial + 1;
                            System.out.println("clasificación de entregas: Alta");
                        } else if (entregas == 250){
                            System.out.println("clasificación de entregas: Normal");
                        } else if (entregas < 250){
                            System.out.println("clasificación de entregas: Baja");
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
                    System.out.println("-------------------------------------");
                    System.out.println("-----INFORME PARCIAL DE ENTREGAS-----");
	                System.out.println("el total procesado del entregas en el grupo es: "+total_grup +" paquetes");
	                System.out.println("registros validos del grupo: "+ val_grup);
	                System.out.println("registros rechazados del grupo: " + no_val_grup);
	                System.out.println("el promedio de entregas es: " +promedio_grup+ " paquetes");
	                System.out.println ("el valor mayor registrado es: " + max_grup + " paquetes");
	                System.out.println ("el valor menor registrado es: " + min_grup+ " paquetes");
// se evalúa la clasificación con 3000 porque al haber 12 registros de hasta 500 productos su máximo es 6000 y desde su mitad se dividen entre alto y bajo	        
                    if (total_grup > 3000){ 
                        System.out.println ("clasificación final: Alta");
                    } else if (total_grup == 3000) {
                        System.out.println ("clasificación final: Media");
                    } else if (total_grup < 3000){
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
                System.out.println("-------------------------------------");
                System.out.println("-----INFORME GENERAL DE ENTREGAS-----");
	            System.out.println("el total procesado de entregas es:  "+total_general +" paquetes");
                System.out.println("el grupo con mayor entregas fue " +mejor_grupo+ " con " +max_total_grup+" paquetes");
	            System.out.println("registros validos del grupo: "+ val_gen+ " y representa el "+porc_validos+ "%");
	            System.out.println("registros rechazados del grupo: " + no_val_gen+ " y representa el "+porc_rechazados+ "%");
	            System.out.println("el promedio de entregas es: " +promedio_gen+ " paquetes");
	            System.out.println ("el valor mayor registrado es: " + max_gen + " paquetes");
	            System.out.println ("el valor menor registrado es: " + min_gen+ " paquetes");
                System.out.println("registros con condición especial (mayores a 250): " + cont_especial);
// se evalúa la clasificación general con promedio_gen tomando 250 como punto medio del rango de 0 a 500 	        
                if (promedio_gen > 250){ 
                    System.out.println ("clasificación final: Alta");
                } else if (promedio_gen == 250) {
                    System.out.println ("clasificación final: Media");
                } else if (promedio_gen < 250){
		            System.out.println("clasificación final: Baja");
                }
            System.out.println("¿desea hacer otro informe? (s: “SI”, n: “NO”)");
            respuesta = sn.next().charAt(0);
            }
            if (opcion == 2){
                if (informe_listo == 1){
                    System.out.println("-------------------------------------");
                    System.out.println("-----INFORME GENERAL DE ENTREGAS-----");
	                System.out.println("el total procesado de entregas es:  "+total_general +" paquetes");
                    System.out.println("el grupo con mayor entregas fue " +mejor_grupo+ " con " +max_total_grup+" paquetes");
	                System.out.println("registros validos del grupo: "+ val_gen+ " y representa el "+porc_validos+ "%");
	                System.out.println("registros rechazados del grupo: " + no_val_gen+ " y representa el "+porc_rechazados+ "%");
	                System.out.println("el promedio de facturas es: " +promedio_gen+ " paquetes");
	                System.out.println ("el valor mayor registrado es: " + max_gen + " paquetes");
	                System.out.println ("el valor menor registrado es: " + min_gen+ " paquetes");
                    System.out.println("registros con condición especial (mayores a 250): " + cont_especial);
                    if (promedio_gen > 250){ 
                        System.out.println ("clasificación final: Alta");
                    } else if (promedio_gen == 250) {
                        System.out.println ("clasificación final: Media");
                    } else if (promedio_gen < 250){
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