import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.print("Introduce la cadena principal: ");
        String cadena = teclado.nextLine();
        
        System.out.print("Introduce la subcadena para comprobar el inicio: ");
        String subcadena = teclado.nextLine();
        
        if (cadena.startsWith(subcadena)) {
            System.out.println("Sí, la cadena comienza por '" + subcadena + "'.");
        } else {
            System.out.println("No, la cadena no comienza por '" + subcadena + "'.");
        }
        
        teclado.close();
    }
}
