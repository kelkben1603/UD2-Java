import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.print("Introduce una cadena de texto: ");
        String cadena = teclado.nextLine();
        
        String entrada1, entrada2;
        
        // Validamos el primer carácter
        do {
            System.out.print("Introduce el carácter a sustituir: ");
            entrada1 = teclado.nextLine();
            if (entrada1.length() != 1) {
                System.out.println("Error: Introduce solo un carácter.");
            }
        } while (entrada1.length() != 1);
        
        // Validamos el segundo carácter
        do {
            System.out.print("Introduce el carácter nuevo: ");
            entrada2 = teclado.nextLine();
            if (entrada2.length() != 1) {
                System.out.println("Error: Introduce solo un carácter.");
            }
        } while (entrada2.length() != 1);
        
        char car1 = entrada1.charAt(0);
        char car2 = entrada2.charAt(0);
        
        // Sustituimos todas las apariciones de car1 por car2
        String resultado = cadena.replace(car1, car2);
        
        System.out.println("Resultado: " + resultado);
        teclado.close();
    }
}

