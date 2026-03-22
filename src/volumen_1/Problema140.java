package volumen_1;

import java.util.Scanner;

public class Problema140 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while(true){
            String linea = sc.nextLine();
            if(linea.startsWith("-")){
                break;
            }
            int[] num = new int[linea.length()];
            String mensaje = "";
            int res = 0;

            for (int i = 0; i < linea.length(); i++) {
                num[i] = Integer.parseInt(linea.charAt(i) + "");
                if (i == linea.length()-1) {
                    mensaje += num[i] + " = ";
                } else {
                    mensaje += num[i] + " + ";
                }
                res += num[i];
            }
            mensaje += res;
            System.out.println(mensaje);
        }
        sc.close();
    }
}
