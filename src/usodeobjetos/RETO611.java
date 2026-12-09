package usodeobjetos;

import java.util.Scanner;

public class RETO611 {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        while (in.hasNext()) {

            int anhoSir = in.nextInt();
            in.nextLine(); 

            int numObras = in.nextInt();
            in.nextLine();

            String primerObra = "";
            int menorAnho = Integer.MAX_VALUE;
            int contador = 0;

            for (int i = 0; i < numObras; i++) {
                int anhoObra = in.nextInt();
                String titulo = in.nextLine();

                if (anhoObra >= anhoSir) {
                    contador++;

                    if (anhoObra < menorAnho) {
                        menorAnho = anhoObra;
                        primerObra = titulo;
                    }
                }
            }

            if (contador == 0) {
                System.out.println("NINGUNA");
            } else if (contador == numObras) {
                System.out.println("TODAS");
            } else {
                System.out.println(primerObra.trim());
            }
        }
    }
}

