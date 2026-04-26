
package bonificacionpc1;

import java.util.Scanner;

public class Ejercico1 {
    
    public static void main(String[] args) {
        
        Scanner lector = new Scanner (System.in); 
        
        //variables
        int horas, minutos, segundos; 
        
        //Entrada de datos 
        System.out.println("Ingrese las horas");
        horas = lector.nextInt();
        System.out.println("Ingrese los minutos");
        minutos = lector.nextInt();
        System.out.println("Ingrese los segundos");
        segundos = lector.nextInt();
        
        //Proceso
        if (horas >24 || horas < 0 || minutos > 59 || minutos < 0 || segundos > 59 || segundos < 0) {
            System.out.println("Las horas que ingreso son invalidas");
            return;
        
        }
        
        segundos ++;
        
        if (segundos ==60){
            segundos =0;
            minutos ++;
            
            if (minutos == 60){
                minutos = 0;
                horas ++;
                
                if(horas == 24) {
                    horas = 0;
            
            }
        
        }
    }
        System.out.println("La hora siguiente es " +horas+ ":"+minutos+ ":" + segundos);
    
}
}
