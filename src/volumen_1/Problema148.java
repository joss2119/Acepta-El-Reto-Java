package volumen_1;

import java.util.Scanner;

public class Problema148 {
    static  final int CONSTANTE = 23 * 60 + 60;
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] m = new String[2];
        int minutos;
        while(true){
            String hora = sc.nextLine();
            if (hora.equals("00:00")){
                break;
            }
            m = hora.split(":");
            minutos = Integer.parseInt(m[0]) * 60 + Integer.parseInt(m[1]);
            System.out.println(CONSTANTE - minutos);
        }

        sc.close();
    }
}
