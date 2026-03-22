/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package semana14;

/**
 *
 * @author Karen
 */
import java.util.Scanner;
public class Semana14 {
    //Funcion con parametros y retornos
   public static String esParOImpar(int numero) {
       if (numero % 2 == 0){
           return "el numero es PAR";
           } else {
           return "el numero es IMPAR";
       }
   }

    
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Ingrese numero");
        int num = entrada.nextInt();
        
        //Llamo la funcion
        String resultado = esParOImpar(num);
        
        //Muestro el resultado
        System.out.println(resultado);
                
    }
    
}
