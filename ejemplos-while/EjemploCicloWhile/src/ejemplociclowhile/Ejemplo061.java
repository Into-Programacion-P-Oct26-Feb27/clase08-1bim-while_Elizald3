/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejemplociclowhile;

import java.util.Locale;
import java.util.Scanner;

/**
 *
 * @author ASUS
 */
public class Ejemplo061 {
    public static void main(String[] args){ 
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        
        
        boolean bandera = true;
        while(bandera==true){
            System.out.println("estoy en el ciclo");
            
            int salir;
            System.out.println("desea salir del ciclo, ingrese -100");
            salir = entrada.nextInt();
            if(salir== -100){
                bandera= false;
            }
        
        }
            
        
    
}
     }
/*
 Si el número es -100, la bandera
 pasa a falso y el ciclo termina. Si es cualquier otro número, vuelve a repetirse infinitamente.
*/