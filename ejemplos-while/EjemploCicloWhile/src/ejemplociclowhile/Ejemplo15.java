/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package ejemplociclowhile;
import java.util.Locale;
import java.util.Scanner;
/**
 *
 * @author reroes
 */
public class Ejemplo15 {
    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        int limite;
        int contador = 1;
        int suma = 0;
        int multiplicar = 1;
        
        System.out.println("Ingrese el Límite"); 
        limite = entrada.nextInt(); // 6
        while (contador <= limite){
            
            if (contador%2!=0) {
                multiplicar = multiplicar + contador;
            }else{
            suma = suma + contador;  
        }
        contador = contador + 1; 
        {
        
        }
        System.out.printf("La suma de los impares es: %d\n", limite, suma);
        System.out.printf("La multiplicación de los impares es: %d\n",multiplicar);
    } 
        }}
    
     
/*
generar un programa que me permita un limite por teclado y presentar la suma de todos los numeros impares que existan 
entre 1 y el limite.
la suma de los pares y se presente la multiplicacion de los impares 

*/ 
// Lo importante: sí entró al while, pero solo una vez. Como no escribes ningún con los resultados, el programa termina y no ves nada en pantalla, por eso parece que no entró.