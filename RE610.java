import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.print("Introduce una palabra o frase: ");
        // Pasamos a minúsculas y quitamos espacios para que funcione también con frases palíndromas
        String original = teclado.nextLine().toLowerCase().replace(" ", "");
        
        String invertida = "";
        
        // Damos la vuelta a la cadena
        for (int i = original.length() - 1; i >= 0; i--) {
            invertida += original.charAt(i);
        }
        
        // En Java, para comparar si dos Strings son iguales se usa .equals(), nunca ==
        if (original.equals(invertida)) {
            System.out.println("Es un palíndromo.");
        } else {
            System.out.println("No es un palíndromo.");
        }
        
        teclado.close();
    }
}
