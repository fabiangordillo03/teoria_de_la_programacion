import java.util.Scanner;

public class Ejer_574 {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        //declaracion de datos
        int CONT_REG = 15;
        int cant_grup = 0, val_grup = 0, no_val_grup = 0, val_gen =0, no_val_gen = 0, cont_especial=0, mejor_grupo=0, i=0, j = 0; 
        float saldo=0.0f, total_grup=0.0f, promedio_grup=0.0f, max_grup=0.0f, total_general=0.0f, promedio_gen = 0.0f; 
        float max_gen=0.0f, max_total_grup=0.0f, porc_validos=0.0f, porc_rechazados=0.0f; 
        float min_grup = 10001.0f;
        float min_gen = 10001.0f;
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
                    min_grup = 10001;
                    System.out.println("proceso del grupo: " +i);
                    for (j = 1; j <= CONT_REG; j++) {
                        System.out.println("ingrese el saldo del registro: " +j);
                        saldo = sn.nextFloat();
                        while ((saldo < 0) || (saldo > 10000)){
                            no_val_grup = no_val_grup + 1;
				            no_val_gen = no_val_gen + 1;
                            System.out.println("ERROR, la cantidad de saldo esta fuera del rango");
                            System.out.println("ingrese el saldo del registro: " +j);
                            saldo = sn.nextFloat();
                        }
                        val_grup = val_grup + 1;
				        val_gen = val_gen + 1;
				        total_grup = total_grup + saldo;
				        total_general = total_general + saldo;
                        if (saldo > max_grup){
					        max_grup = saldo;
                        }
                        if (saldo > max_gen) {
					        max_gen = saldo;
                        }
				        if (saldo < min_grup){
					        min_grup = saldo;
                        }
                        if (saldo < min_gen) {
					        min_gen = saldo;
                        }
				        if (saldo > 5000){
					        cont_especial = cont_especial + 1;
                            System.out.println("clasificación de saldo existente: Alta");
                        } else if (saldo == 5000){
                            System.out.println("clasificación de saldo existente: Normal");
                        } else if (saldo < 5000){
                            System.out.println("clasificación de saldo existente: Baja");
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
                    System.out.println("------------------------------------");
                    System.out.println("-----INFORME PARCIAL FINANCIERO-----");
	                System.out.println("el total procesado de saldo en el grupo es: "+total_grup +" $");
	                System.out.println("registros validos del grupo: "+ val_grup);
	                System.out.println("registros rechazados del grupo: " + no_val_grup);
	                System.out.println("el promedio de saldo es: " +promedio_grup+ " $");
	                System.out.println ("el valor mayor registrado es: " + max_grup + " $");
	                System.out.println ("el valor menor registrado es: " + min_grup+ " $");
// se evalúa la clasificación con 75000 porque al haber 15 registros de hasta 10000 productos su máximo es 150000 y desde su mitad se dividen entre alto y bajo	        
                    if (total_grup > 75000){ 
                        System.out.println ("clasificación final: Alta");
                    } else if (total_grup == 75000) {
                        System.out.println ("clasificación final: Media");
                    } else if (total_grup < 75000){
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
                System.out.println("------------------------------------");
                System.out.println("-----INFORME GENERAL FINANCIERO-----");
	            System.out.println("el total procesado de saldo es: "+total_general +" $");
                System.out.println("el grupo con mayor saldo fue " +mejor_grupo+ " con " +max_total_grup+" $");
	            System.out.println("registros validos del grupo: "+ val_gen+ " y representa el "+porc_validos+ "%");
	            System.out.println("registros rechazados del grupo: " + no_val_gen+ " y representa el "+porc_rechazados+ "%");
	            System.out.println("el promedio de saldo es: " +promedio_gen+ " $");
	            System.out.println ("el valor mayor registrado es: " + max_gen + " $");
	            System.out.println ("el valor menor registrado es: " + min_gen+ " $");
                System.out.println("registros con condición especial (mayores a 5000): " + cont_especial);
// se evalúa la clasificación general con promedio_gen tomando 5000 como punto medio del rango de 0 a 10000	        
                if (promedio_gen > 5000){ 
                    System.out.println ("clasificación final: Alta");
                } else if (promedio_gen == 5000) {
                    System.out.println ("clasificación final: Media");
                } else if (promedio_gen < 5000){
		            System.out.println("clasificación final: Baja");
                }
            System.out.println("¿desea hacer otro informe? (s: “SI”, n: “NO”)");
            respuesta = sn.next().charAt(0);
            }
            if (opcion == 2){
                if (informe_listo == 1){
                    System.out.println("------------------------------------");
                    System.out.println("-----INFORME GENERAL FINANCIERO-----");
	                System.out.println("el total procesado de saldo es: "+total_general +" $");
                    System.out.println("el grupo con mayor saldo fue " +mejor_grupo+ " con " +max_total_grup+" $");
	                System.out.println("registros validos del grupo: "+ val_gen+ " y representa el "+porc_validos+ "%");
	                System.out.println("registros rechazados del grupo: " + no_val_gen+ " y representa el "+porc_rechazados+ "%");
	                System.out.println("el promedio de saldo es: " +promedio_gen+ " $");
	                System.out.println ("el valor mayor registrado es: " + max_gen + " $");
	                System.out.println ("el valor menor registrado es: " + min_gen+ " $");
                    System.out.println("registros con condición especial (mayores a 5000): " + cont_especial); 
                    if (promedio_gen > 5000){ 
                        System.out.println ("clasificación final: Alta");
                    } else if (promedio_gen == 5000) {
                        System.out.println ("clasificación final: Media");
                    } else if (promedio_gen < 5000){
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