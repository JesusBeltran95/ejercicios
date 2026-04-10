public class EjercicioPalindromo {
    public static int esPalindromo(String palabra) {
        // Caso base: si tiene 0 o 1 caracteres, es palíndromo [cite: 62]
        if (palabra.length() <= 1) {
            return 1;
        }
        
        // Comparar primer y último carácter [cite: 59]
        if (palabra.charAt(0) == palabra.charAt(palabra.length() - 1)) {
            // Llamada recursiva con la subcadena interna [cite: 61]
            return esPalindromo(palabra.substring(1, palabra.length() - 1));
        } else {
            // Si son diferentes, no es palíndromo [cite: 60]
            return 0;
        }
    }

    public static void main(String[] args) {
        System.out.println("¿'level' es palíndromo?: " + esPalindromo("level")); // Salida: 1 [cite: 63]
        System.out.println("¿'hello' es palíndromo?: " + esPalindromo("hello")); // Salida: 0 [cite: 66]
    }
}