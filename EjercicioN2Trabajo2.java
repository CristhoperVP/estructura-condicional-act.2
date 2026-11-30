import java.util.Scanner;
        
public class EjercicioN2Trabajo2 {

   
    public static void main (String[] args) {
    
                Scanner entrada = new 
            Scanner (System.in);
    
        int edad;
    
        System.out.println("ingresa tu edad."); 
        edad = entrada.nextInt();

        if (edad >= 18){
        System.out.println("mayor de edad");
        }else{
            System.out.println("menor de edad");
        }
    }
}
        

