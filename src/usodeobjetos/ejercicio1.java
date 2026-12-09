

package usodeobjetos;

import java.util.Scanner;


public class ejercicio1 {
    
    private static boolean añoBisiesto(int año){
        return(año % 400 == 0) ||
                (año % 4 == 0 && año % 100 != 0);
    }
    
    private static int diasMes(int mes, int año){
        if (mes == 2)
            if (añoBisiesto(año))
                return 29;
            else
                return 28;
            
        else if(mes == 4 || mes == 6 || mes == 9 || mes == 11)
            return 30;
        else
            return 31;
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Año: ");
        int año = in.nextInt();
        
        System.out.println("Mes: ");
        int mes = in.nextInt();
        
        System.out.println(diasMes(mes, año));
        
    }
    
}
