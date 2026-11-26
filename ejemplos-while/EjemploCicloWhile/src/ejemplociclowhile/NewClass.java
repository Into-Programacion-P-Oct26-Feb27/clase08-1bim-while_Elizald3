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
public class NewClass {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        entrada.useLocale(Locale.US);
        String ganador = "";
        int tiempoGanador = 0;
        int n;
        int tiempoCorredor;
      //  int tiempoSegundos;
        int tiempoMinutos;
        int tiempoTotal = 0;
        
        System.out.println("Ingrese n");
        n = entrada.nextInt();
        
        for (int i=0; i<n; i++){
            System.out.println("Corredor "+(i+1));
            
            System.out.println("Ingrese tiempo de corredor");
            tiempoCorredor = entrada.nextInt();
            
            tiempoMinutos = tiempoCorredor / 60;
            
            System.out.println("Tiempo minutos" + tiempoMinutos);
            
            
            if (tiempoCorredor < 1200){
                System.out.println("Elite");
            }else{
                if(tiempoCorredor>1200 && tiempoCorredor<1800){
                    System.out.println("Buen ritmo");
                }else{
                    if(tiempoCorredor>=1800){
                        System.out.println("Recreativo");
                    }
                }
            }
           
                       
            if (i==0 || tiempoCorredor < tiempoGanador){
                tiempoGanador = tiempoCorredor;
                ganador = "Corredor "+(i+1);
            }
            
            tiempoTotal = tiempoTotal + tiempoCorredor;
            
            
        } 
        
        System.out.println("=========================");
        System.out.println("GANADOR "+ ganador);
        
        System.out.println("TiempoPromedio" + tiempoTotal/n);
        
    }
}
