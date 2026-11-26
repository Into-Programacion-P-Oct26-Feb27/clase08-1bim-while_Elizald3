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
public class Ejemplo064 {
    public static void main(String[] args){ 
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US); 
        
entrada.useLocale(Locale.US);

boolean bandera = true;
String pais;
String capital;
String reporte = "";
int contador = 0;



while (bandera == true) {
    System.out.println("ingrese un pais");
    pais = entrada.nextLine();

    System.out.println("ingrese la capital del pais");
    capital = entrada.nextLine();

    reporte = String.format("%s%s\t%s\n", reporte, pais, capital);

    String salir;
    System.out.println("desea salir del ciclo, ingrese si");
    salir = entrada.nextLine();
    if (salir.equals("si")) {
        bandera = false;
    }
}
reporte = String.format("%s total paises ingresados %d\n", reporte, contador);
System.out.printf("%s\n", reporte);
        }
    } 
    
        
    

     
/*
 Si el número es -100, la bandera
 pasa a falso y el ciclo termina. Si es cualquier otro número, vuelve a repetirse infinitamente.
el ususario debe ingresar por teclado los paices y sus capital y que al final debemos acumularlos en una cadena 
y asi mismo que se muestren en pantalla 

chile
y tambien que muestre cuantos pises ingresan y que los muestre en pantalla
*/