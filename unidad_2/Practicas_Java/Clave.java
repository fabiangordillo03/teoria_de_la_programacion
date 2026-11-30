import java.util.Scanner;

public class Clave {
    public static void main(String[] args) {
        Scanner sn = new Scanner(System.in);
        String clave = "12345";
        String clave_i = "";
        System.out.println("ingrese la clave: ");
        clave_i = sn.next();
        /*
         * for (int i = 1; i <= 3; i++){
         * if (clave_i == clave){
         * break;
         * }
         * i++
         * if (i == 3){
         * System.out.println("cuenta bloqueada, intente mas tarde");
         * break;
         * }
         * }
         */
        int i = 1;
        while (i <= 3) {
            if (clave_i != clave) {
                System.out.println("clave incorrecta, intenta nuevamente: ");
                clave_i = sn.next();
                i++;
                if (i == 3) {
                    System.out.println("cuenta bloqueada, intente mas tarde");
                    break;
                }
            } else {
                System.out.println("clave correcta");
                break;
            }
        }
        sn.close();
    }
}
