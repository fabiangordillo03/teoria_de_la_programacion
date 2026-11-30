import java.util.Scanner;

public class Factorial {
    public static void main(String[] args){
        Scanner sn = new Scanner(System.in);
        long n;
        long factorial = 1;
        System.out.println("ingrese un numero: ");
        n = sn.nextLong();
        for (long i = 1; i <= n; i++) {
            factorial = i * factorial; 
        }
        System.out.println("El factorial de " + n + " es: " + factorial);
        sn.close();
    }
}