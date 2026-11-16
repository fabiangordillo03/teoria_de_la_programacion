import java.util.Scanner;

public class Hola {
    public static void main(String[] args) {
        float a, b, c = 0.0f;
        int option = 0;
        int respuesta = 1;
        Scanner sc = new Scanner(System.in);
        //leer
        //scanf
        //menu
        System.out.println("bienvenido a la calculadora \n Menu");
        System.out.println("opcion 1: suma");
        System.out.println("opcion 2: resta");
        System.out.println("opcion 3: multiplicacion");
        System.out.println("opcion 4: division");
        option = sc.nextInt();
        //datos
        while(respuesta == 1){
        System.out.println("ingrese a:");
        a = sc.nextFloat();
        System.out.println("ingrese b:");
        b = sc.nextFloat();
        switch (option) {
            case 1: 
                c = a + b;
                System.out.println("la suma de " +a+ " y " +b+ " es: " +c);
                
                break;
            case 2: 
                c = a - b;
                System.out.println("la resta de " +a+ " y " +b+ " es: " +c);
                
                break;
            case 3: 
                c = a * b;
                System.out.println("la multiplicacion de " +a+ " y " +b+ " es: " +c);
                
                break;
            case 4: 
                c = a / b;
                System.out.println("la division de " +a+ " y " +b+ " es: " +c);
                
                break;
            
            default: 
                System.out.println("pendejo elige bien");
        }
        System.out.println("presione 1 si desea continuar: ");
        respuesta = sc.nextInt();
        System.out.println("opcion 1: suma");
        System.out.println("opcion 2: resta");
        System.out.println("opcion 3: multiplicacion");
        System.out.println("opcion 4: division");
        option = sc.nextInt();
    }
            sc.close();
    }
}
//System.out.println("Desea continuar? presione ")
//if(sc.next().equalsIgnoreCase("s")){
//bteak;
//}