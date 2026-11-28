
package Modelos;

import javax.swing.JOptionPane;

public class Sistema_Notas {
    static final int CANTIDAD = 120;
    
    public static void ingresarNotas(double []notas, String [] nombres){
        for (int i=0; i < CANTIDAD; i++){
           double nota;
           
           nombres[i] = JOptionPane.showInputDialog("Ingrese el nombre del alumno "+(i+1)+" : ");
           
           do{
               nota = Double.parseDouble(JOptionPane.showInputDialog(null, "Ingrese la nota de "+nombres[i]+" : "));
               
               if(nota < 0 || nota > 20){
                   JOptionPane.showMessageDialog(null, "Ingresa una nota válida (0-20).");
               }
           }while (nota<0 || nota>20);
           
           notas[i] = nota;
        }
    }
    
    public static void mostrarNotas(double [] notas, String [] nombres){
        for(int i=0; i < notas.length; i++){
            System.out.println("Nota de  "+nombres[i]+" : "+notas[i]);
        }
    }
    
    
    public static void ordenarNotas(double[] notas, String [] nombres){
        int intercambios = 0;
        
        for(int i=0; i < notas.length - 1; i++){
            boolean huboIntercambio = false;
            for(int j=0; j < notas.length-i-1; j++){
                if (notas[j] > notas[j+1]){
                    double auxiliar = notas[j];
                    notas[j] = notas[j+1];
                    notas[j+1] = auxiliar;
                    
                    String auxiliarNombres = nombres[j];
                    nombres[j] = nombres[j+1];
                    nombres[j+1] = auxiliarNombres;
                    
                    intercambios++;
                    huboIntercambio = true;
                }
            }
            
            System.out.println("\n=====PASADA "+(i+1)+"=====");
            mostrarNotas(notas, nombres);
            
            if(!huboIntercambio){
                break;
            }
        }
        
        System.out.println("\n======NOTAS ORDENADAS======");
        mostrarNotas(notas, nombres);
        
        System.out.println("\nTotal de intercambios realizados: "+intercambios);
    }
         
}
