import java.util.Scanner;

public class Ejer_123 {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        //declaracion de datos
        int CONT_REG = 15;
        int cant_producto, total_procesado, stock, i, j, regis_val, regis_no_val = 0; //i == contador de estudiantes y j == contador de registros
        float promedio, val_mayor, val_menor = 0.0f; 
        char respuesta = 's';
        //entrada
        do {
            total_procesado = 0;;
		    regis_val = 0;
		    regis_no_val = 0;
		    val_mayor = 0.0f;
		    val_menor = 1001;
            System.out.println("ingrese la cantidad de productos: ");
            cant_producto = sn.nextInt();
            //proceso
            for (i = 1; i <= cant_producto; i++) {
                System.out.println("proceso del producto: "+i);
                for (j = 1; j <= CONT_REG; j++){
                    System.out.println("ingrese las unidades del registro: " + j);
                    stock = sn.nextInt();
                    while ((stock < 0) || stock > 1000 ) {
                        regis_no_val = regis_no_val + 1;
				        System.out.println("ERROR, la cantidad de unidades no está dentro del rango");
                        System.out.println("ingrese las unidades del registro: " + j);
                        stock = sn.nextInt();
                    }
                    regis_val += 1;
                    total_procesado = total_procesado + stock;
                    if (stock > val_mayor){
                        val_mayor = stock;
                    }
                    if (stock < val_menor){
                        val_menor = stock;
                    }
                    if (stock > 500) {
                        System.out.println("clasificación de productos: Alta\n");
                    } else {
                        System.out.println("clasificación de productos: Normal\n");
                    }
                }
            }
            if (regis_val > 0) {
                promedio = total_procesado / regis_val;
            } else {
                promedio = 0;
            }
            //salida
            System.out.println("------------------------------------------------");
            System.out.println("-----INFORME DE ADMINISTRACION DE PRODUCTOS-----");
	        System.out.println("el total procesado es: " + total_procesado + " unidades");
	        System.out.println("registros validos: "+ regis_val);
	        System.out.println("registros rechazados: " + regis_no_val);
	        System.out.println("el promedio de los productos registrados es: " + promedio+ " unidades");
	        System.out.println ("el valor mayor registrado es: " + val_mayor+ " unidades");
	        System.out.println ("el valor menor registrado es: " + val_menor+ " unidades");
// se evalúa la clasificación con 7500 porque al haber 15 registros de hasta 1000 ventas su máximo es 15000 y desde su mitad se dividen entre alto y bajo	        
            if (total_procesado > 7500){ 
                System.out.println ("clasificación final: Alta");
            } else if (total_procesado == 7500) {
                System.out.println ("clasificación final: Media");
            } else if (total_procesado < 7500){
		        System.out.println("clasificación final: Baja");
            } 
	        System.out.println ("¿desea procesar otro informe? (s: “SI”, n: “NO”)");
            respuesta = sn.next().charAt(0);
        } while (respuesta == 's' || respuesta == 'S' );
        sn.close();
}
}
