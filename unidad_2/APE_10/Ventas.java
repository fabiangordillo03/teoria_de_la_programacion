import java.util.Scanner;
public class Ventas {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        Float CAFE = 1.50f;
        Float SANDWICH = 2.50f;
        Float JUGO_NAT = 1.00f;
        Float total_ventas = 0.0f;
        int cant_clientes = 0;
        String nombre_cliente = "";
        int tipo_producto = 0;
        int cantidad_producto = 0;
        float valor_pagar = 0.0f;
        System.out.println("ingrese la cantidad de clientes: ");
        cant_clientes = sn.nextInt();
        for (int i = 1; i <= cant_clientes; i++) {
            System.out.println("Ingrese el nombre del cliente: " + i);
            nombre_cliente = sn.next();
            System.out.println("Ingrese el tipo de producto (1: CAFE, 2: SANDWICH, 3: JUGO NATURAL): ");
            tipo_producto = sn.nextInt();
            while (tipo_producto != 1 && tipo_producto != 2 && tipo_producto != 3) {
                System.out.println("Tipo de producto no válido. Ingrese nuevamente (1: CAFE, 2: SANDWICH, 3: JUGO NATURAL): ");
                tipo_producto = sn.nextInt();
            }
            System.out.println("ingrese la cantidad de productos: ");
            cantidad_producto = sn.nextInt();
            switch (tipo_producto) {
                case 1:
                    valor_pagar = CAFE * cantidad_producto;
                    System.out.println("cliente: " + nombre_cliente);
                    System.out.println("El valor a pagar es: " + valor_pagar);
                    break;
                case 2:
                    valor_pagar = SANDWICH * cantidad_producto;
                    System.out.println("cliente: " + nombre_cliente);
                    System.out.println("El valor a pagar es: " + valor_pagar);
                    break;
                case 3:
                    valor_pagar = JUGO_NAT * cantidad_producto;
                    System.out.println("cliente: " + nombre_cliente);
                    System.out.println("El valor a pagar es: " + valor_pagar);
                    break;
            }
            total_ventas += valor_pagar;
        }
        System.out.println("----VENTAS DEL DIA ----");
        System.out.println("El total de ventas es: " + total_ventas);
        sn.close();
    }
}