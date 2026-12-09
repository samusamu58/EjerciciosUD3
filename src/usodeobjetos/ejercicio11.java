
package usodeobjetos;

import java.util.Scanner;


public class ejercicio11 {
      
    public static boolean esNumeroPerfecto(int n) {
        if (n <= 0) {
            return false; // Solo números positivos pueden ser perfectos
        }

        int sumaDivisores = 0;
        // Iteramos hasta n/2 porque ningún divisor propio puede ser mayor que n/2
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) {
                sumaDivisores += i;
            }
        }

        return sumaDivisores == n;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Ingrese un número entero positivo: ");

        try {
            int numero = in.nextInt();

            if (numero <= 0) {
                System.out.println("Debe ingresar un número entero positivo.");
                return;
            }

            if (esNumeroPerfecto(numero)) {
                System.out.println(numero + " es un número perfecto.");
            } else {
                System.out.println(numero + " no es un número perfecto.");
            }
        } catch (Exception e) {
            System.out.println("Entrada inválida. Debe ingresar un número entero.");
        } finally {
            
        }
    }
}

    
       
    

