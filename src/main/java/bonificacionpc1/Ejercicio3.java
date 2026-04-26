package bonificacionpc1;

import java.util.Scanner;


public class Ejercicio3 {
    
    public static void main(String[] args) {
        Scanner lector = new Scanner(System.in);
        
        //Variables 
        int opcion;
        double radio, lado, base, altura, area;
        
        //Entrada de datos y menu de opciones
        System.out.println(" --- Calculadora de area --- ");
        System.out.println("1. Circulo");
        System.out.println("2. Cuadrado");
        System.out.println("3. Triangulo");
        System.out.println("4. Rectangulo");
        System.out.println("Eliga una figura");
        opcion = lector.nextInt();
        
        //Proceso
        switch (opcion) {
            case 1: 
                System.out.println("Ingrese el radio del circulo");
                radio = lector.nextDouble();
                
                area = 3.1416 * radio * radio; 
                System.out.println("El area del circulo es: " + area);
                break;
                
            case 2:
                System.out.println("Ingrese un lado del cuadrado");
                lado = lector.nextDouble();
                
                area = lado * lado;
                System.out.println("El area del cuadradoo es: " + area);
                break; 
                
            case 3: 
                System.out.println("Ingrese la base del triangulo");
                base = lector.nextDouble(); 
                System.out.println("Ingrese la altura del triangulo");
                altura = lector.nextDouble();
                
                area = base * altura / 2;
                System.out.println("El area del triangulo es:  " + area);
                break;
                
            case 4:
                System.out.println("Ingrese la base del rectangulo");
                base = lector.nextDouble(); 
                System.out.println("Ingrese la altura del rectangulo");
                altura = lector.nextDouble();
                
                area = base * altura;
                System.out.println("El area del rectangulo es: " + area);
                
            default: 
                System.out.println("Eeeoe Figura Invalida");
                
        
        
        }
                
        
        
    }
    
}
