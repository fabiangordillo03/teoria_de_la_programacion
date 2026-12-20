import java.util.Scanner;

public class Ejer_122 {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        //declaracion de datos
        int CONT_REG = 15;
        int cant_vendedores, i, j, regis_val, regis_no_val = 0; //i == contador de estudiantes y j == contador de registros
        float promedio, total_vendido, total_procesado, val_mayor, val_menor = 0.0f; 
        char respuesta = 's';
        //entrada
        do {
            total_procesado = 0.0f;
		    regis_val = 0;
		    regis_no_val = 0;
		    val_mayor = 0.0f;
		    val_menor = 5001;
            System.out.println("ingrese la cantidad de vendedores: ");
            cant_vendedores = sn.nextInt();
            //proceso
            for (i = 1; i <= cant_vendedores; i++) {
                System.out.println("proceso del vendedor: "+i);
                for (j = 1; j <= CONT_REG; j++){
                    System.out.println("ingrese las ventas del registro: " + j);
                    total_vendido = sn.nextFloat();
                    while ((total_vendido < 100) || total_vendido > 5000 ) {
                        regis_no_val = regis_no_val + 1;
				        System.out.println("ERROR, el total de ventas no está dentro del rango");
                        System.out.println("ingrese las ventas del registro: " + j);
                        total_vendido = sn.nextFloat();
                    }
                    regis_val += 1;
                    total_procesado = total_procesado + total_vendido;
                    if (total_vendido > val_mayor){
                        val_mayor = total_vendido;
                    }
                    if (total_vendido < val_menor){
                        val_menor = total_vendido;
                    }
                    if (total_vendido > 2500) {
                        System.out.println("clasificación de ventas: Alta\n");
                    } else {
                        System.out.println("clasificación de ventas: Normal\n");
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
            System.out.println("-----INFORME DE VENTAS COMERCIALES-----");
	        System.out.println("el total procesado es: " + total_procesado + " $");
	        System.out.println("registros validos: "+ regis_val);
	        System.out.println("registros rechazados: " + regis_no_val);
	        System.out.println("el promedio de las ventas ingresadas es: " + promedio+ " $");
	        System.out.println ("el valor mayor registrado es: " + val_mayor+ " $");
	        System.out.println ("el valor menor registrado es: " + val_menor+ " $");
// se evalúa la clasificación con 37500 porque al haber 15 registros de hasta 5000 ventas su máximo es 75000 y desde su mitad se dividen entre alto y bajo	        
            if (total_procesado > 37500){ 
                System.out.println ("clasificación final: Alta");
            } else if (total_procesado == 37500) {
                System.out.println ("clasificación final: Media");
            } else if (total_procesado < 37500){
		        System.out.println("clasificación final: Baja");
            } 
	        System.out.println ("¿desea procesar otro informe? (s: “SI”, n: “NO”)");
            respuesta = sn.next().charAt(0);
        } while (respuesta == 's' || respuesta == 'S' );
        sn.close();
}
}