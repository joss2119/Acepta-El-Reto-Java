package volumen_1;

import java.util.Scanner;

public class Problema191 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int c = sc.nextInt();

        for (int i = 0; i < c; i++) {

            int[] datos = new int[3];
            for (int j = 0; j < 3; j++) {
                datos[j] = sc.nextInt();
            }
            int r = 0;
            int t = datos[0] * datos[1];
            for (int j = 1; j < datos[0]; j++) {
                r += datos[2];
                t -= r;
            }
            System.out.println(t);
        }

        sc.close();
    }
}
