    import java.util.Scanner;

    public class Ejer_568 {
        public static void main(String[] args) {
            Scanner sn = new Scanner(System.in);
            //declaracion de datos
            int CONT_REG = 12;
            int cant_grup = 0, val_grup = 0, no_val_grup = 0, val_gen =0, no_val_gen = 0, cont_especial=0, mejor_grupo=0, i=0, j = 0;
            float importe=0.0f, total_grup=0.0f, promedio_grup=0.0f, max_grup=0.0f, impuesto_grup=0.0f, total_general=0.0f, promedio_gen = 0.0f; 
            float max_gen=0.0f, impuesto_gen=0.0f, max_total_grup=0.0f, porc_validos=0.0f, porc_rechazados=0.0f, tasa_impuesto = 0.0f; 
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
                    System.out.println("ingrese la tasa de impuesto: ");
                    tasa_impuesto = sn.nextFloat();
                    if (tasa_impuesto > 0) {
                        tasa_impuesto = tasa_impuesto / 100;
                    }
                    cont_especial = 0;
                    for (i =1; i <= cant_grup; i++){
                        val_grup = 0; no_val_grup = 0; 
                        total_grup = 0.0f; promedio_grup = 0.0f; max_grup = 0.0f; impuesto_grup = 0.0f;
                        min_grup = 10001;
                        System.out.println("proceso del grupo: " +i);
                        for (j = 1; j <= CONT_REG; j++) {
                            System.out.println("ingrese el importe: " +j);
                            importe = sn.nextFloat();
                            while ((importe < 1) || (importe > 10000)){
                                no_val_grup = no_val_grup + 1;
                                no_val_gen = no_val_gen + 1;
                                System.out.println("ERROR, la cantidad del importe esta fuera del rango");
                                System.out.println("ingrese el importe: " +j);
                                importe = sn.nextFloat();
                            }
                            val_grup = val_grup + 1;
                            val_gen = val_gen + 1;
                            total_grup = total_grup + importe;
                            total_general = total_general + importe;
                            impuesto_grup = total_grup * tasa_impuesto;
                            if (importe > max_grup){
                                max_grup = importe;
                            }
                            if (importe > max_gen) {
                                max_gen = importe;
                            }
                            if (importe < min_grup){
                                min_grup = importe;
                            }
                            if (importe < min_gen) {
                                min_gen = importe;
                            }
                            if (importe > 5000){
                                cont_especial = cont_especial + 1;
                                System.out.println("clasificación de facturas: Alta");
                            } else if (importe == 5000){
                                System.out.println("clasificación de facturas: Normal");
                            } else if (importe < 5000){
                                System.out.println("clasificación de facturas: Baja");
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
                        System.out.println("-----INFORME PARCIAL DE FACTURAS-----");
                        System.out.println("el total procesado de facturas en el grupo es:  "+total_grup +" $, con un impuesto de "+impuesto_grup+" $");
                        System.out.println("registros validos del grupo: "+ val_grup);
                        System.out.println("registros rechazados del grupo: " + no_val_grup);
                        System.out.println("el promedio de facturas es: " +promedio_grup+ " $");
                        System.out.println ("el valor mayor registrado es: " + max_grup + " $");
                        System.out.println ("el valor menor registrado es: " + min_grup+ " $");
    // se evalúa la clasificación con 60000 porque al haber 12 registros de hasta 10000 productos su máximo es 120000 y desde su mitad se dividen entre alto y bajo	        
                        if (total_grup > 60000){ 
                            System.out.println ("clasificación final: Alta");
                        } else if (total_grup == 60000) {
                            System.out.println ("clasificación final: Media");
                        } else if (total_grup < 60000){
                            System.out.println("clasificación final: Baja");
                        }
                    }
                    impuesto_gen = total_general * tasa_impuesto;
                    if (val_gen > 0){
                        promedio_gen = total_general / val_gen;
                    } else {
                        promedio_gen = 0.0f;
                    }
                    if ((val_gen + no_val_gen) > 0){
                        porc_validos = (float) val_gen / (val_gen + no_val_gen) * 100.0f;
                        porc_rechazados = (float) no_val_gen / (val_gen + no_val_gen) * 100.0f;}
                    System.out.println("-------------------------------------");
                    System.out.println("-----INFORME GENERAL DE FACTURAS-----");
                    System.out.println("el total procesado de facturas es:  "+total_general +" $, con un impuesto de "+impuesto_gen+" $");
                    System.out.println("el grupo con mayor valor fue " +mejor_grupo+ " con " +max_total_grup+" $");
                    System.out.println("registros validos del grupo: "+ val_gen+ " y representa el "+porc_validos+ "%");
                    System.out.println("registros rechazados del grupo: " + no_val_gen+ " y representa el "+porc_rechazados+ "%");
                    System.out.println("el promedio de facturas es: " +promedio_gen+ " $");
                    System.out.println ("el valor mayor registrado es: " + max_gen + " $");
                    System.out.println ("el valor menor registrado es: " + min_gen+ " $");
                    System.out.println("registros con condición especial (mayores a 5000): " + cont_especial);
    // se evalúa la clasificación general con promedio_gen tomando 5000 como punto medio del rango de 1 a 10000 	        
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
                        System.out.println("-------------------------------------");
                        System.out.println("-----INFORME GENERAL DE FACTURAS-----");
                        System.out.println("el total procesado de facturas es:  "+total_general +" $, con un impuesto de "+impuesto_gen+" $");
                        System.out.println("el grupo con mayor valor fue " +mejor_grupo+ " con " +max_total_grup+" $");
                        System.out.println("registros validos del grupo: "+ val_gen+ " y representa el "+porc_validos+ "%");
                        System.out.println("registros rechazados del grupo: " + no_val_gen+ " y representa el "+porc_rechazados+ "%");
                        System.out.println("el promedio de facturas es: " +promedio_gen+ " $");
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