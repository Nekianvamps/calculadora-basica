package Calculadora;

import java.util.Scanner;

public class Calculadora {

    public static void main(String[] args) {
      
        double numero1;
        double numero2;
        double resultado;
        int opcion = 0;
        
        Scanner entrada = new Scanner(System.in);
        
        System.out.print(" Ingrese el primer numero: ");
        numero1 = entrada.nextDouble();
        
        System.out.print(" Ingrese el segundo numero: ");
        numero2 = entrada.nextDouble();
        
        System.out.println(" Seleccione una operacion: ");
        System.out.println(" 1. Suma ");
        System.out.println(" 2. Resta ");
        System.out.println(" 3. Multiplicacion ");
        System.out.println(" 4. Division ");
        
        System.out.print(" Ingrese una opcion: ");
        opcion = entrada.nextInt();
        
        switch (opcion) {
            
            case 1: 
                resultado = numero1 + numero2;
                System.out.println( " El resultado es: " + resultado );
                break;
                
            case 2: 
                resultado = numero1 - numero2;
                System.out.println( " El resultado es: " + resultado );
                break;   
                
            case 3: 
                resultado = numero1 * numero2;
                System.out.println( " El resultado es: " + resultado );
                break;  
                
            case 4: 
                if ( numero2 != 0)  { 
                resultado = numero1 / numero2;
                System.out.println( " El resultado es: " + resultado );
            } else {
                    System.out.println(" No se puede dividir entre cero. ");
                    }
                break;    
                
            default:
                System.out.println(" Opcion no valida. ");
        }
        
        entrada.close();
        
    }
}
        