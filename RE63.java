import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.print("Introduce una cadena de texto: ");
        String cadena = teclado.nextLine();
        
        String entradaCaracter;
        // Bucle para pedir el carácter hasta que escriba exactamente 1 letra
        do {
            System.out.print("Introduce un único carácter: ");
            entradaCaracter = teclado.nextLine();
            if (entradaCaracter.length() != 1) {
                System.out.println("Error: Debes introducir solo un carácter.");
            }
        } while (entradaCaracter.length() != 1);
        
        char caracter = entradaCaracter.charAt(0); // Convertimos el texto de 1 letra a tipo 'char'
        int contador = 0;
        
        // Recorremos la cadena buscando coincidencias
        for (int i = 0; i < cadena.length(); i++) {
            if (cadena.charAt(i) == caracter) {
                contador++; // Sumamos 1 cada vez que coincide
            }
        }
        
        System.out.println("El carácter '" + caracter + "' aparece " + contador + " veces.");
        teclado.close();
    }
}
