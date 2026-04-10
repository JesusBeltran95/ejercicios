public class EjercicioFuncionRecursiva {
    
    // Variable para rastrear el número total de llamadas a la función
    private static int contadorLlamadas = 0;

    /**
     * Implementación de la función f(n) = n - f(n - 1) + f(n - 2)
     * @param n El número a evaluar
     * @return El resultado de la función
     */
    public static int f(int n) {
        contadorLlamadas++;
        
        // Casos base (basados en la estructura típica de estas funciones)
        if (n == 0) return 0;
        if (n == 1) return 1;
        
        // Caso recursivo
        return n - f(n - 1) + f(n - 2);
    }

    public static void main(String[] args) {
        int n = 5;
        
        // Reiniciamos el contador y ejecutamos
        contadorLlamadas = 0;
        int resultado = f(n);
        
        System.out.println("--- Análisis de f(" + n + ") ---");
        System.out.println("Resultado final: " + resultado);
        System.out.println("Total de invocaciones realizadas: " + contadorLlamadas);
        
        // Explicación del flujo para f(3) como ejemplo corto
        // f(3) = 3 - f(2) + f(1)
        //          |       |
        //          |       -> retorna 1
        //          -> f(2) = 2 - f(1) + f(0)
        //                        |      |
        //                        -> 1   -> 0
    }
}