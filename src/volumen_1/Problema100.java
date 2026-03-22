package volumen_1;

import java.util.Arrays;
import java.util.Scanner;

public class Problema100 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final int KAPREKAR = 6174;

        int casos = sc.nextInt();
        for  (int i = 0; i < casos; i++) {
            int numero = sc.nextInt();
            if (numero == KAPREKAR) {
                System.out.println("0");
            } else if (numero % 1111 == 0) {
                System.out.println("8");
            } else {
                int repeticiones = 0;
                while (numero != KAPREKAR) {
                    String linea = String.format("%04d", numero);
                    String[] digitos = linea.split("");
                    Arrays.sort(digitos);
                    String cadenaMenor = "";
                    for (String digito : digitos) {
                        cadenaMenor += digito;
                    }
                    for (int j = 0; j < 2; j++) {
                        String aux = digitos[j];
                        digitos[j] = digitos[digitos.length - j - 1];
                        digitos[digitos.length - j - 1] = aux;
                    }
                    String cadenaMayor = "";
                    for (String digito : digitos) {
                        cadenaMayor += digito;
                    }
                    int mayor = Integer.parseInt(cadenaMayor);
                    int menor = Integer.parseInt(cadenaMenor);
                    numero = mayor - menor;
                    repeticiones++;
                }
                System.out.println(repeticiones);
            }


        }

        sc.close();
    }
}
