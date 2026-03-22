package volumen_1;

import java.util.Scanner;

public class Problema149 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while(sc.hasNext()) {
            int a = sc.nextInt();
            int[] b = new int[a];
            for (int i = 0; i < a; i++) {
                b[i] = sc.nextInt();
            }
            if (b.length == 1) {
                System.out.println(b[0]);
            } else {
                int aux = 0;
                for (int i = 0; i < b.length; i++) {
                    if (b[i] > aux) {
                        aux = b[i];
                    }
                }
                System.out.println(aux);
            }

        }

        sc.close();
    }
}
