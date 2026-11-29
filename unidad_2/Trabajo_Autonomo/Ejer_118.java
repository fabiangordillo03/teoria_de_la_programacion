import java.util.Scanner;

public class Ejer_118 {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        //declaracion de datos
        int CONT_REG = 12;
        int cant_fact, i, j, cant_reg_si, cant_reg_no = 0; //i == contador de facturas y j == contador de registros
        float impor, impu, total_proceso, tasa_impu, promedio, val_mayor, val_menor = 0.0f;
        char respuesta = 's';
        //entrada
        do {
            total_proceso = 0.0f;
		    cant_reg_si = 0;
		    cant_reg_no = 0;
		    val_mayor = 0.0f;
		    val_menor = 100001;
            System.out.println("ingrese la cantidad de facturas: ");
            cant_fact = sn.nextInt();
            System.out.println("ingrese la tasa de impuesto: ");
            tasa_impu = sn.nextFloat();
            //proceso
            if (tasa_impu > 0 && tasa_impu <= 100){//si agergan un numero entero como porcentaje
                tasa_impu = tasa_impu/100;
            }
            for (i = 1; i <= cant_fact; i++) {
                System.out.println("procesando factura: "+i);
                for (j = 1; j <= CONT_REG; j++){
                    System.out.println("ingrese el importe:" + j);
                    impor = sn.nextFloat();
                    while ((impor < 1) || impor > 10000 ) {
                        cant_reg_no = cant_reg_no + 1;
				        System.out.println("ERROR, el importe no está dentro del rango");
                        System.out.println("ingrese el importe: " + j);
                        impor = sn.nextFloat();
                    }
                    cant_reg_si += 1;
                    total_proceso = total_proceso + impor;
                    if (impor > val_mayor){
                        val_mayor = impor;
                    }
                    if (impor < val_menor){
                        val_menor = impor;
                    }
                    if (impor > 5000) {
                        System.out.println("importe alto\n");
                    } else {
                        System.out.println("importe normal\n");
                    }

                }
            }
            impu = total_proceso * tasa_impu;
            if (cant_reg_si > 0) {
                promedio = total_proceso / cant_reg_si;
            } else {
                promedio = 0;
            }
            //salida
            System.out.println("--------------------------------------");
            System.out.println("-----INFORME FINAL DE FACTURACION-----");
	        System.out.println("el total procesado es: " + total_proceso + "$ con un impuesto de " + impu + "$");
	        System.out.println("registros validos: "+ cant_reg_si);
	        System.out.println("registros rechazados: " + cant_reg_no);
	        System.out.println("el promedio de los importes calculado es: " + promedio+ "$");
	        System.out.println ("el valor mayor registrado es: " + val_mayor+ "$");
	        System.out.println ("el valor menor registrado es: " + val_menor+ "$");
// se evalua la clasificación con 60000 porque al haber 12 registros de hasta 10000 dólares su máximo es 120000 y desde su mitad se dividen entre alto y bajo
	        if (total_proceso > 60000){ 
                System.out.println ("clasificación final: Alta");
            } else if (total_proceso == 60000) {
                System.out.println ("clasificación final: Media");
            } else if (total_proceso < 60000){
		        System.out.println("clasificación final: Baja");
            } 
	        System.out.println ("¿desea procesar otro informe? (s: “SI”, n: “NO”)");
            respuesta = sn.next().charAt(0);
        } while (respuesta == 's' || respuesta == 'S' );
        sn.close();
} 
}