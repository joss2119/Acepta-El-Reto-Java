package volumen_1;

import java.util.Scanner;

public class Problema157 {
    static final int CONSTANTE = 365;
    public static void main(String[] args) {
        int[] anio = {31, 28, 31, 30, 31, 30, 31, 31, 30, 31, 30, 31};
        Scanner sc = new Scanner(System.in);
        int casos = sc.nextInt();
        int dia, mes, transcurridos;
        for(int i = 0; i < casos; i++) {
            transcurridos = 0;
            dia = sc.nextInt();
            mes = sc.nextInt();
            for (int j = 0; j < mes - 1;j++) {
                transcurridos += anio[j];
            }
            System.out.println(CONSTANTE - (transcurridos + dia));
        }
        sc.close();
    }
}
