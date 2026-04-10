package TGR;
import TGR.contarCaminos;

public class Main {
    
    public static void main(String[] args) {
        // Ejemplo del taller: Cuadrícula 3x3
        // El destino para una 3x3 empezando en (0,0) es (2,2)
        contarCaminos cm = new contarCaminos();
        
        int filasDestino = 2; 
        int columnasDestino = 2;

        int totalCaminos = cm.contarCaminos(0, 0, filasDestino, columnasDestino);

        System.out.println("--- Taller: Caminos en la Granja ---");
        System.out.println("Dimensiones: " + (filasDestino + 1) + "x" + (columnasDestino + 1));
        System.out.println("Número de caminos válidos: " + totalCaminos);
    }
    
}
