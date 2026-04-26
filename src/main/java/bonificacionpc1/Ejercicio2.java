
package bonificacionpc1;

import java.util.Scanner;


public class Ejercicio2 {
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        
        //Variables
        int horas, horasExtras;
        double tarifa, recargoExtra, bono, sueldoNeto, sueldoNormal;
        
        //Entradada de datos
        System.out.println("Ingrese la tarifa de las horas ");
        tarifa = lector.nextDouble();
        System.out.println("Ingrese las horas trabajadas ");
        horas = lector.nextInt();
        
        //Proceso 
        if (horas > 40) {
            sueldoNormal = tarifa *40;
            horasExtras = horas - 40;
            recargoExtra = horasExtras * ( tarifa * 1.50 );
            
        } else {
            sueldoNormal = horas * tarifa;
            recargoExtra = 0;
        
        }
        
        //Operador temario para el bono
        bono = (sueldoNormal + recargoExtra > 1500) ?  100 : 0;
        
        sueldoNeto = sueldoNormal + recargoExtra + bono;
        
        System.out.println("--- BOLETA DE PAGO ---");
        System.out.printf("Sueldo por horas normales: S/. %.2f%n", sueldoNormal);
        System.out.printf("Sueldo por horas extra es: S/ %.2f%n", recargoExtra);
        System.out.printf("Bono de movilidad aplicado: S/. %.2f%n", bono);
        System.out.printf("Total neto a pagar es: S/. %.2f%n", sueldoNeto);
        
    }
}
