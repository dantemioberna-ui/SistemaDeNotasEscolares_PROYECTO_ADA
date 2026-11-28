
package Programa;
import Modelos.Sistema_Notas;
public class Main {
    public static void main(String[] args) {
        double [] notas = new double[120];
        String [] nombres = new String[120];
        
        System.out.println("======= SISTEMA DE NOTAS ESCOLARES ========");
        
        Sistema_Notas.ingresarNotas(notas, nombres);
        
        System.out.println("\n===== ORDEN ORIGINAL DE LAS NOTAS =====");
        
        Sistema_Notas.mostrarNotas(notas, nombres);
        
        long inicio = System.nanoTime();
        
        System.out.println("\nORDENANDO NOTAS...");
        
        Sistema_Notas.ordenarNotas(notas, nombres);
        
        long fin = System.nanoTime();
        
        long tiempoEjecucion = fin - inicio;
        
        System.out.println("Finalizado");
        
        System.out.println("Tiempo de ejecucion del algoritmo: "+tiempoEjecucion/1000000f+
        " milisegundos = "+tiempoEjecucion+" nanosegundos");
        
    }
}
