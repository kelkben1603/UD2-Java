import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.print("Introduce una cadena para invertirla: ");
        String cadena = teclado.nextLine();
        
        String invertida = "";
        
        // Recorremos desde el final hasta el principio
        for (int i = cadena.length() - 1; i >= 0; i--) {
            invertida += cadena.charAt(i); // Vamos pegando las letras en la nueva cadena
        }
        
        System.out.println("Cadena invertida: " + invertida);
        teclado.close();
    }
}

