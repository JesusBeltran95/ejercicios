public class SolucionRecursiva {

    /**
     * Calcula la solución recursiva para una serie dada.
     * Basado en la estructura del PDF:
     * Caso base: n <= 0
     * Caso recursivo: n + solucion(n - 1)
     */
    public static int calcularSumaRecursiva(int n) {
        // 1. Caso Base: Es fundamental para detener la recursión
        // y evitar el error StackOverflowError.
        if (n <= 0) {
            return 0;
        } 
        
        // 2. Caso Recursivo: La función se llama a sí misma
        // reduciendo el problema (n - 1).
        else {
            return n + calcularSumaRecursiva(n - 1);
        }
    }

    public static void main(String[] args) {
        int numero = 5;
        int resultado = calcularSumaRecursiva(numero);
        
        System.out.println("--- Ejercicio: Solución Recursiva ---");
        System.out.println("La suma recursiva de " + numero + " es: " + resultado);
        
        // Explicación del rastreo (Trace):
        // calcularSumaRecursiva(5) -> 5 + f(4)
        // calcularSumaRecursiva(4) -> 4 + f(3)
        // calcularSumaRecursiva(3) -> 3 + f(2)
        // calcularSumaRecursiva(2) -> 2 + f(1)
        // calcularSumaRecursiva(1) -> 1 + f(0)
        // calcularSumaRecursiva(0) -> 0 (Caso Base)
    }
}