import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.print("Introduce la cadena principal: ");
        String cadena = teclado.nextLine();
        
        System.out.print("Introduce la subcadena a buscar: ");
        String subcadena = teclado.nextLine();
        
        if (cadena.contains(subcadena)) {
            System.out.println("Sí, la cadena contiene '" + subcadena + "'.");
        } else {
            System.out.println("No, la cadena no contiene '" + subcadena + "'.");
        }
        
        teclado.close();
    }
}
