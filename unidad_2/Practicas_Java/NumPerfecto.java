import java.util.Scanner;

public class NumPerfecto {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numero = 0;
        int suma = 0;
        int respuesta = 1;
        while (respuesta == 1){
            System.out.print("Ingrese un número: ");
            numero = sc.nextInt();
            for (int i = 1; i < numero ; i++){
                if (numero % i == 0){
                    suma = suma + i;
                }
            }
            if (suma == numero){
                System.out.println("El número " + numero + " es perfecto");
            } else {
                System.out.println("El número " + numero + " no es perfecto");
            }
            System.out.println("desea ingresar otro numero? presione 1.");
            respuesta = sc.nextInt();
        }
        sc.close();
}
}