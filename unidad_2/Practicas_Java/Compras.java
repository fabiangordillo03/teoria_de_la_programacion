import java.util.Scanner;

public class Compras {
        public static void main(String[] args){
            Scanner sn = new Scanner(System.in);
            float DESCUENTO = 0.05f;
            float producto = 0.0f;
            float total = 0.0f;
            int cant_prod = 0; int contador = 0;
            int i = 1;
            //entrada
            System.out.println("Ingrese la cantidad de productos: ");
            cant_prod = sn.nextInt();
            //proceso
            
           /* for (int i = 1; i <= cant_prod; i++){
                System.out.println("Ingrese el precio del producto " + i + ": ");
                producto = sn.nextFloat();
                total = total + producto;
                contador = contador + 1;
            }*/
            while(i <= cant_prod){
                System.out.println("Ingrese el precio del producto " + i + ": ");
                producto = sn.nextFloat();
                total = total + producto;
                contador = contador + 1;
                i++;
            }
            //salida
             if (total > 100){
                total = total - (total * DESCUENTO);
                System.out.println("El total a pagar es: " + total + " con descuento del 5% ");
                } else {
                System.out.println("El total a pagar es: " + total);
            }
            sn.close();
        }
    }

