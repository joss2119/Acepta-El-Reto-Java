package volumen_1;

import java.util.Scanner;

public class Problema171 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true){
            int colinas = sc.nextInt();
            if (colinas == 0) {
                break;
            }
            int[] alturas = new int[colinas];
            for (int i = 0; i < colinas; i++) {
                alturas[i] = sc.nextInt();
            }
            int construir = 0;
            int masAlta = 0;
            for (int i = colinas - 1; i >= 0; i--) {
                if (alturas[i] > masAlta) {
                    masAlta = alturas[i];
                    construir++;
                }
            }
            System.out.println(construir);
        }
        sc.close();
    }
}
