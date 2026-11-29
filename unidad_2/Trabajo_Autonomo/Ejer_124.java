import java.util.Scanner;

public class Ejer_124 {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        //declaracion de datos
        int CONT_REG = 15;
        int cant_clientes, i, j, regis_val, regis_no_val = 0; //i == contador de estudiantes y j == contador de registros
        float promedio, saldo, total_procesado, val_mayor, val_menor = 0.0f; 
        char respuesta = 's';
        //entrada
        do {
            total_procesado = 0.0f;
		    regis_val = 0;
		    regis_no_val = 0;
		    val_mayor = 0.0f;
		    val_menor = 10001;
            System.out.println("ingrese la cantidad de clientes: ");
            cant_clientes = sn.nextInt();
            //proceso
            for (i = 1; i <= cant_clientes; i++) {
                System.out.println("proceso del cliente: "+i);
                for (j = 1; j <= CONT_REG; j++){
                    System.out.println("ingrese el saldo del registro: " + j);
                    saldo = sn.nextFloat();
                    while ((saldo < 0) || saldo > 10000 ) {
                        regis_no_val = regis_no_val + 1;
				        System.out.println("ERROR, la cantidad de saldo no está dentro del rango");
                        System.out.println("ingrese el saldo del registro: " + j);
                        saldo = sn.nextFloat();
                    }
                    regis_val += 1;
                    total_procesado = total_procesado + saldo;
                    if (saldo > val_mayor){
                        val_mayor = saldo;
                    }
                    if (saldo < val_menor){
                        val_menor = saldo;
                    }
                    if (saldo > 5000) {
                        System.out.println("clasificación de saldo: Alta\n");
                    } else {
                        System.out.println("clasificación de saldo: Normal\n");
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
            System.out.println("-----INFORME DE SISTEMA BANCARIO-----");
	        System.out.println("el total procesado es: " + total_procesado + " $");
	        System.out.println("registros validos: "+ regis_val);
	        System.out.println("registros rechazados: " + regis_no_val);
	        System.out.println("el promedio de los saldos registrados es: " + promedio+ " $");
	        System.out.println ("el valor mayor registrado es: " + val_mayor+ " $");
	        System.out.println ("el valor menor registrado es: " + val_menor+ " $");
// se evalúa la clasificación con 75000 porque al haber 15 registros de hasta 10000 dolares su máximo es 150000 y desde su mitad se dividen entre alto y bajo	        
            if (total_procesado > 75000){ 
                System.out.println ("clasificación final: Alta");
            } else if (total_procesado == 75000) {
                System.out.println ("clasificación final: Media");
            } else if (total_procesado < 75000){
		        System.out.println("clasificación final: Baja");
            } 
	        System.out.println ("¿desea procesar otro informe? (s: “SI”, n: “NO”)");
            respuesta = sn.next().charAt(0);
        } while (respuesta == 's' || respuesta == 'S' );
        sn.close();
    }
}
