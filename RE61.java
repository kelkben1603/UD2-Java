import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.print("Introduce una cadena de texto: ");
        String cadena = teclado.nextLine(); // Lee toda la línea escrita
        
        // Recorremos desde la posición 0 hasta el final de la cadena
        for (int i = 0; i < cadena.length(); i++) {
            System.out.println(cadena.charAt(i)); // Muestra la letra de la posición i
        }
        
        teclado.close();
    }
}
