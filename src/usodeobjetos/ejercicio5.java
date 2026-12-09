
package usodeobjetos;

import java.util.Scanner;


public class ejercicio5 {
     private static boolean esVocal(char letra) {
        return letra == 'a' || letra == 'e' || letra == 'i'
             || letra == 'o' || letra == 'u'; 
    }
     private static int cuentaVocales(String texto){
         int contador = 0;
        
         for (int i = 0; i < texto.length(); i++) {
             if (esVocal(texto.charAt(i)))
                 contador++;
             
              
             
             
         }
         return contador;
     }
     
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Texto:");
        String texto = in.nextLine();
        
        System.out.println(100 * cuentaVocales(texto) / texto.length());
    }
    
}
