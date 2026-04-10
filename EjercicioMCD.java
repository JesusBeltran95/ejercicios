public class EjercicioMCD {
    public static int calcularMCD(int a, int b) {
        // Caso base: si b es 0, el MCD es a 
        if (b == 0) {
            return a;
        }
        // Caso recursivo: MCD(b, a mod b) 
        return calcularMCD(b, a % b);
    }

    public static void main(String[] args) {
        int a = 48, b = 18;
        System.out.println("MCD de " + a + " y " + b + " es: " + calcularMCD(a, b)); // Salida: 6 [cite: 53]
    }
}