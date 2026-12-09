package usodeobjetos;

import java.util.Scanner;

public class Usodeobjetos {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Número: ");

        int n = in.nextInt();
        boolean esPrimo = true;

        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                break;
            }

        }

        if (esPrimo) {
            System.out.println("Primo");
        } else {
            System.out.println("No es Primo");
        }

    }

}
