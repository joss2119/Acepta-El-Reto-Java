package volumen_1;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Problema117 {
	public static void main(String[] args) {
        Scanner lectura = new Scanner (System.in);
        List<String> nombres = new ArrayList<>();

        int n = lectura.nextInt();
        for (int i = 0; i < n; i++) {
            lectura.next();
            nombres.add(lectura.next());
        }

        for (int i = 0; i < n; i++) {
            System.out.println("Hola, "+nombres.get(i)+".");
        }
        lectura.close();
    }
}
