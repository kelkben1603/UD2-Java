import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.print("Introduce tu nombre y apellidos: ");
        String nombreCompleto = teclado.nextLine().trim();
        
        // Separamos el nombre y los apellidos por espacios
        String[] palabras = nombreCompleto.split("\\s+");
        String iniciales = "";
        
        // Recorremos cada palabra para coger su primera letra
        for (int i = 0; i < palabras.length; i++) {
            char primeraLetra = palabras[i].charAt(0);
            iniciales += Character.toUpperCase(primeraLetra);
        }
        
        System.out.println("Tus iniciales son: " + iniciales);
        teclado.close();
    }
}

