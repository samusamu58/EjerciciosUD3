package usodeobjetos;

import java.util.Scanner;

public class ejercicio4 {

    private static boolean esVocal(char letra) {
        return letra == 'a' || letra == 'e' || letra == 'i'
                || letra == 'o' || letra == 'u' || letra == 'A' || letra == 'E'
                || letra == 'I' || letra == 'O' || letra == 'U';
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        char letra;

        System.out.print("Ingresa un caracter: ");
        letra = in.next().charAt(0);

        System.out.println((esVocal(letra)) ? "Es vocal" : "No es vocal");

    }

}
