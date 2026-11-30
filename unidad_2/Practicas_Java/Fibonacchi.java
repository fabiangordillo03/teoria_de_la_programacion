import java.util.Scanner;

public class Fibonacchi {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        int fibonacci = 1;
        int numero_serie = 0;
        int fibonacci_i = 0;
        int fibonacci_ret = 0;
        System.out.println("Ingrese hasta la cantidad de terminos");
        numero_serie = sn.nextInt();

        for (int i = 1; i <= numero_serie; i++) {
            if (i == 1) {
                fibonacci_ret = 1;
            } else {
                fibonacci_ret = fibonacci_i + fibonacci;
                fibonacci_i = fibonacci;
                fibonacci = fibonacci_ret;
            }
            System.out.println("serie: " + i + " valor: " + fibonacci_ret);
        }
        sn.close();
    }
}
