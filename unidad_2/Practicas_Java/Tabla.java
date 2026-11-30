import java.util.Scanner;

public class Tabla {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        int tabla = 0;
        int n = 0;
        int i = 1;
        int resultado = 0;
        System.out.println("Ingrese la tabla que desea: ");
        tabla = sn.nextInt();
        System.out.println("ingrese hasta que numero desea multiplicar:");
        n = sn.nextInt();
        for (i = 1; i <= n; i++) {
            resultado = tabla * i;
            System.out.println(tabla + " x " + i + " = " + resultado);
        }
        sn.close();
    }
}