package usodeobjetos;

import java.util.Scanner;

  

    public class ejrcicio2 {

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
    
    
    /**
     * Método que verifica la validez de una fecha.
     * @param fecha Fecha en formato dd/mm/aaaa.
     * @return Devuelve un booleano que indica si la fecha es valida.
     */
    private static boolean esFechaValida(String fecha){
        int diasMax;
         int dia = Integer.parseInt(fecha.substring(0, 2));
        int mes = Integer.parseInt(fecha.substring(3, 5));
        int año = Integer.parseInt(fecha.substring(6));
        
        if (mes >= 1 && mes <= 12){
        diasMax = diasMes (mes, año);
        return (dia <= diasMax);

        } else
            return false;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        int dia, mes, año;
        int diasMax;

        System.out.println("Fecha: ");
        String fecha = in.nextLine();
       
        System.out.println((esFechaValida(fecha))? "Fecha valida" : "Fecha invalida");
        
        

    }
       } 
