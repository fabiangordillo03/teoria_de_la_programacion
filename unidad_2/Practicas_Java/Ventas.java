import java.util.Scanner;

public class Ventas{
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String codigo_venta = "";
    String nombre_cliente = "";
    String nombre_producto = "";
    int cantidad_unitaria = 0;
    float precio_unitario = 0.0f;
    float precio_total = 0.0f;
    float total_ventas = 0.0f;
    int ventas = 0;
    String fin = "fin";
    String fin2 = "";
    do {
        //entrada
        System.out.println("ingrese codigo de venta");
        codigo_venta = sc.nextLine();
        System.out.println("ingrese nombre del cliente");
        nombre_cliente = sc.nextLine();
        System.out.println("ingrese el nombre del producto");
        nombre_producto = sc.nextLine();
        System.out.println("ingrese la cantidad del producto");
        cantidad_unitaria = sc.nextInt();
        System.out.println("ingrese el precio del producto");
        precio_unitario = sc.nextFloat();

        //proceso
        precio_total = (float)cantidad_unitaria * precio_unitario;
        total_ventas = total_ventas + precio_total;
        ventas = ventas + 1;

        //salida
        System.out.println("proceso de ventas");
        System.out.println(codigo_venta);
        System.out.println("cliente: "+nombre_cliente);
        System.out.println("nombre del producto: " +nombre_producto);
        System.out.println("cantidad del producto: " +cantidad_unitaria);
        System.out.println("total vendido del cliente: "+precio_total);
        nombre_cliente = "";
        nombre_producto = "";
        cantidad_unitaria = 0;
        precio_unitario = 0.0f;
        precio_total = 0.0f;

        System.out.println("si desea finalizar escriba fin, sino escriba continuar");
        fin2 = sc.nextLine();
    } while (!fin.equals(fin2));
        System.out.println("total de ventas en el dia: "+ventas);
        System.out.println("total de ventas: " +total_ventas);
    sc.close();
    }
}