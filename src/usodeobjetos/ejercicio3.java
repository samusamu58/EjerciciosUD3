
package usodeobjetos;


public class ejercicio3 {
    

    public static String determinarTipo(double lado1, double lado2, double lado3) {
        
        if (lado1 <= 0 || lado2 <= 0 || lado3 <= 0) {
            return "Error: las longitudes deben ser positivas.";
        }
        if (lado1 + lado2 <= lado3 || lado1 + lado3 <= lado2 || lado2 + lado3 <= lado1) {
            return "No es un triángulo válido.";
        }

        
        if (lado1 == lado2 && lado2 == lado3) {
            return "Equilátero";
        } else if (lado1 == lado2 || lado1 == lado3 || lado2 == lado3) {
            return "Isósceles";
        } else {
            return "Escaleno";
        }
    }

    public static void main(String[] args) {
        System.out.println(determinarTipo(5, 5, 5)); 
        System.out.println(determinarTipo(5, 5, 3));
        System.out.println(determinarTipo(4, 5, 6)); 
    
    }
}

    

