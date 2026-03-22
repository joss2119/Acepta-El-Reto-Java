package volumen_1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Problema114 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        List<Integer> resultados = new ArrayList<>();

        int numCasos = sc.nextInt();

        for (int i = 0; i < numCasos; i++) {
            int num = sc.nextInt();

            if (num >= 5) {
                System.out.println(0);
            } else if (num == 4) {
                System.out.println(4);
            } else if (num == 3) {
                System.out.println(6);
            } else if (num == 2) {
                System.out.println(2);
            } else if (num == 1 || num == 0) {
                System.out.println(1);
            }
        }


        sc.close();
    }
}
