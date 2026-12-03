import java.util.Scanner;

public class Derivada {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String cadena = "";

        while (true) {
            System.out.println("--Menu--");
            System.out.println("1. Regla de la constante");
            System.out.println("2. Regla de la potencia");
            System.out.println("3. Regla de la constante función");
            System.out.println("4. Regla de la suma");
            System.out.println("5. Regla de la resta");
            System.out.println("6. Regla de la multiplicación");
            System.out.println("7. Regla del cociente");
            System.out.println("8. Salir");

            System.out.print("Ingrese una opción: ");
            int opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    System.out.println("Ingrese la derivada de la constante: ");
                    cadena = sc.next();
                    if (!cadena.contains("x")) {
                        System.out.println("Su derivada es: 0");
                    } else {
                        System.out.println("Con la regla de la constante no se puede calcular");
                    }
                    System.out.println("Para continuar presione 1: ");
                    if (sc.nextInt() == 1) {
                        continue;
                    } else {
                        break;
                    }
                case 2:
                    System.out.println("Ingrese la derivada de la potencia: ");
                    cadena = sc.next();
                    if (cadena.contains("^")) {
                        String[] partes = cadena.split("x\\^");
                        float coeficiente = Float.parseFloat(partes[0]);
                        float exponente = Float.parseFloat(partes[1]);
                        float nuevo_coeficiente = coeficiente * exponente;
                        float nuevo_exponente = exponente - 1;
                        System.out.println("Su derivada es: " + nuevo_coeficiente + "x^" + nuevo_exponente);
                    } else {
                        System.out.println("Con la regla de la potencia no se puede calcular");

                    }
                    System.out.println("Para continuar presione 1: ");
                    if (sc.nextInt() == 1) {
                        continue;
                    } else {
                        break;
                    }
                case 3:
                    System.out.println("Ingrese la derivada de la constante función: ");
                    cadena = sc.next();
                    if (cadena.contains("x^")) {
                        String[] parte = cadena.split("x\\^");
                        float constante = Float.parseFloat(parte[0]);
                        float exponente = Float.parseFloat(parte[1]);
                        float nuevo_coeficiente = constante * exponente;
                        float nuevo_exponente = exponente - 1;
                        System.out.println("Su derivada es: " + nuevo_coeficiente + "x^" + nuevo_exponente);
                    } else {
                        System.out.println("Con la regla de la constante función no se puede calcular");
                    }
                    System.out.println("Para continuar presione 1: ");
                    if (sc.nextInt() == 1) {
                        continue;
                    } else {
                        break;
                    }

                case 4:
                    System.out.println("Ingrese la derivada de la suma:");
                    cadena = sc.next();
                    if (cadena.contains("+")) {
                        String[] terminos = cadena.split("\\+");
                        String resultado = "";
                        for (int i = 0; i < terminos.length; i++) {
                            String[] partes = terminos[i].split("x\\^");
                            float coeficiente = Float.parseFloat(partes[0]);
                            float exponente = Float.parseFloat(partes[1]);
                            float nuevo_coeficiente = coeficiente * exponente;
                            float nuevo_exponente = exponente - 1;
                            resultado += nuevo_coeficiente + "x^" + nuevo_exponente;
                            if (i < terminos.length - 1) {
                                resultado = resultado + " + ";
                            }
                        }
                        System.out.println("Su derivada es: " + resultado);
                    } else {
                        System.out.println("Con la regla de la suma no se puede calcular");
                    }
                    System.out.println("Para continuar presione 1: ");
                    if (sc.nextInt() == 1) {
                        continue;
                    } else {
                        break;
                    }

                case 5:
                    System.out.println("Ingrese la derivada de la resta:");
                    cadena = sc.next();
                    if (cadena.contains("-")) {
                        String[] terminos = cadena.split("\\-");
                        String resultado = "";
                        for (int i = 0; i < terminos.length; i++) {
                            String[] partes = terminos[i].split("x\\^");
                            float coeficiente = Float.parseFloat(partes[0]);
                            float exponente = Float.parseFloat(partes[1]);
                            float nuevo_coeficiente = coeficiente * exponente;
                            float nuevo_exponente = exponente - 1;
                            resultado += nuevo_coeficiente + "x^" + nuevo_exponente;
                            if (i < terminos.length - 1) {
                                resultado = resultado + " - ";
                            }
                        }
                        System.out.println("Su derivada es: " + resultado);
                    } else {
                        System.out.println("Con la regla de la resta no se puede calcular");
                    }
                    System.out.println("Para continuar presione 1: ");
                    if (sc.nextInt() == 1) {
                        continue;
                    } else {
                        break;
                    }
                case 6:
                    System.out.println("Ingrese la derivada de la multiplicación:");
                    cadena = sc.next();
                    if (cadena.contains("*")) {
                        String[] terminos = cadena.split("\\*");
                        String resultado = "";
                        for (int i = 0; i < terminos.length; i++) {
                            String[] partes = terminos[i].split("x\\^");
                            float coeficiente = Float.parseFloat(partes[0]);
                            float exponente = Float.parseFloat(partes[1]);
                            float nuevo_coeficiente = coeficiente * exponente;
                            float nuevo_exponente = exponente - 1;
                            resultado += nuevo_coeficiente + "x^" + nuevo_exponente;
                            if (i < terminos.length - 1) {
                                resultado = resultado + " * ";
                            }
                        }
                        System.out.println("Su derivada es: " + resultado);
                    } else {
                        System.out.println("Con la regla de la multiplicación no se puede calcular");
                    }
                    System.out.println("Para continuar presione 1: ");
                    if (sc.nextInt() == 1) {
                        continue;
                    } else {
                        break;
                    }
                case 7:
                    System.out.println("Ingrese la derivada del cociente:");
                    cadena = sc.next();
                    if (cadena.contains("/")) {
                        String[] terminos = cadena.split("\\/");
                        String resultado = "";
                        for (int i = 0; i < terminos.length; i++) {
                            String[] partes = terminos[i].split("x\\^");
                            float coeficiente = Float.parseFloat(partes[0]);
                            float exponente = Float.parseFloat(partes[1]);
                            float nuevoCoeficiente = coeficiente * exponente;
                            float nuevoExponente = exponente - 1;
                            resultado += nuevoCoeficiente + "x^" + nuevoExponente;
                            if (i < terminos.length - 1) {
                                resultado = resultado + " / ";
                            }
                        }
                        System.out.println("Su derivada es: " + resultado);
                    } else {
                        System.out.println("Con la regla del cociente no se puede calcular");
                    }
                    System.out.println("Para continuar presione 1: ");
                    if (sc.nextInt() == 1) {
                        continue;
                    } else {
                        break;
                    }
                case 8:
                    System.out.println("Programa cerrado");
                    return;
            }
            sc.close();
        }
    }
}