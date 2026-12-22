import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.print("Introduce una frase: ");
        String frase = teclado.nextLine().trim(); // Quitamos espacios al inicio y al final
        
        if (frase.isEmpty()) {
            System.out.println("La frase tiene 0 palabras.");
        } else {
            // Cortamos la frase por los espacios en blanco
            String[] palabras = frase.split("\\s+");
            System.out.println("La frase tiene " + palabras.length + " palabras.");
        }
        
        teclado.close();
    }
}

