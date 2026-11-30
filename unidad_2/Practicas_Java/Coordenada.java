import java.util.Scanner;

public class Coordenada {

    public float num(String cadena){
        //float numero = 0.0f;
        String num = "";

        for(int j = 0; j < cadena.length(); j++){
            if(Character.isDigit(cadena.charAt(j)) || cadena.charAt(j) == '-'||cadena.charAt(j) == '.'){
                num = num+cadena.charAt(j);
            }
        }
        return Float.parseFloat(num);
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        String coordenada = "";
        float  x = 0.0f;
        float y = 0.0f;
        String aux = "";
        Coordenada rp = new Coordenada();

        System.out.println("ingrese la coordenada rectangular. Ejm: (9 ; -2)");
        coordenada = sc.nextLine();
        for(int i = 0; i < coordenada.trim().length(); i++){
            if (coordenada.charAt(i) == ';') {
                x = rp.num(aux);
                aux = "";
            } else {
                aux = aux + coordenada.charAt(i);
            }
        }
        y = rp.num(aux);
        System.out.println("X: " + x + " y: " + y);
    sc.close();
}
}
