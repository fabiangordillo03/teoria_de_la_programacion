public class Fragmentar {
    //1, 4, ana, brigit, guallas, 6
    /*
    1
    4
    ana
    */ 
    public static void main(String[] args) {
        String cadena = "nagua, 1, 4, ana, brigit, guallas, 6";
        String aux = "";
        for (int i = 0; i < cadena.length(); i++){
            if (cadena.charAt(i) == ','){
                System.out.println(aux.trim());
                aux = "";
            } else {
                aux = aux+cadena.charAt(i);
                System.out.println("es numero--> " +Character.isDigit(cadena.charAt(i)));
                System.out.println("es numero--> " +Character.isLetter(cadena.charAt(i)));
            }
        }
    }
}
