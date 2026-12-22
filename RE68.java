import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        
        System.out.print("Introduce una cadena con mayúsculas y minúsculas: ");
        String cadena = teclado.nextLine();
        
        String resultado = "";
        
        for (int i = 0; i < cadena.length(); i++) {
            char letra = cadena.charAt(i);
            
            if (Character.isUpperCase(letra)) {
                resultado += Character.toLowerCase(letra); // Si es mayúscula, la pasamos a minúscula
            } else if (Character.isLowerCase(letra)) {
                resultado += Character.toUpperCase(letra); // Si es minúscula, la pasamos a mayúscula
            } else {
                resultado += letra; // Si es un espacio, número o símbolo, lo dejamos igual
            }
        }
        
        System.out.println("Cadena invertida en mayúsculas/minúsculas: " + resultado);
        teclado.close();
    }
}
