package volumen_1;

import java.util.Scanner;

public class Problema155 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while(true){
            int num1 = sc.nextInt();
            int num2 = sc.nextInt();
            if (num1 < 0 || num2 < 0 ){
                break;
            }
            System.out.println((num1*2) + (num2*2));
        }
        sc.close();
    }
}
