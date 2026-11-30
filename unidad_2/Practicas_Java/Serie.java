
public class Serie {
    /**
     * metodo que permite calcular el factorial
     * 
     * @param numero Numero que se desea sacar del factorial
     * @return el factorial en integer
     */
    public Integer calcularfactorial(Integer numero) {
        Integer factorial = 1;
        for (int j = 1; j <= numero; j++) {
            factorial = j * factorial;
        }
        return factorial;
    }

    // fibonnaci
    // dato entrada --- elemento a generar en la serie
    // dato de salida --- numero fibonacci perteneciente al elemento
    /**
     * metodo para calcular el fibonacci
     * 
     * @param elemento elemento de la serie a calcular
     * @return el elemento calculado de la serie
     */
    public Integer calcularFibonacci(Integer elemento) {
        Integer fibonacci = 1;
        Integer a = 0;
        Integer b = 1;
        for (int k = 0; k < elemento; k++) {
            fibonacci = a + b;
            a = b;
            b = fibonacci;
        }
        return fibonacci;
    }

    public static void main(String[] args) {
        Serie serieO = new Serie();
        int n = 10;
        int impar = 1;
        Integer factorial = 1;

        Integer fibonacci = 1;
        Integer b = 1;

        String serie = "";
        String serie_i = "";
        int signo = 1;
        char signo1 = '+';
        for (int i = 1; i < n; i++) {
            factorial = serieO.calcularfactorial(impar);

            fibonacci = serieO.calcularFibonacci(b);
            
            serie = serie + signo + impar + "!" + "/" + fibonacci + " ";
            serie_i = serie_i + signo1 + factorial + " ";
            impar = impar + 2;
            signo = signo * -1;
            signo1 = (signo < 0) ? '-' : '+';
            
        }

        System.out.printf(serie.substring(1));
        System.out.printf(serie_i.substring(1));
    }

}
