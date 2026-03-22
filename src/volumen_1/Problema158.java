package volumen_1;

import java.util.Scanner;

public class Problema158 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int casos = sc.nextInt();
        int saltosArriba, saltosAbajo, posActual, posSiguiente;
        for (int i = 0; i < casos; i++) {
            saltosArriba = 0;
            saltosAbajo = 0;
            int numMuros = sc.nextInt();
            posActual = sc.nextInt();
            for (int j = 1; j < numMuros; j++) {
                posSiguiente = sc.nextInt();
                if (posActual < posSiguiente) {
                    saltosArriba++;
                } else if (posActual > posSiguiente) {
                    saltosAbajo++;
                }
                posActual = posSiguiente;
            }
            System.out.println(saltosArriba + " " + saltosAbajo);
        }
        sc.close();
    }
}
