import java.util.Scanner;

public class PalabraInversa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String palabra = "";
        String invertida = "";
        System.out.println("Ingrese una palabra: ");
        palabra = sc.nextLine();
        invertida = "";
        for (int i = 0; i < palabra.length() ; i++){
            invertida = palabra.charAt(i) + invertida;
        }
        System.out.println("La palabra invertida es: " + invertida);
        sc.close();
        /*for (int i = palabra.length() - 1; i >= 0 ; i--){
            invertida = invertida + palabra.charAt(i);
        }
        System.out.println("La palabra invertida es: " + invertida);
        sc.close();*/

}
}
//para contar sin espacios dato.trim().length()
//sea mayuscula dato.toUpperCase()
//sea minuscula dato.toLowerCase()  
//charAt(numero) para obtener un caracter de la palabra
