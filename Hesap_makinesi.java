/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package hesap_makinesi;

import java.util.Scanner;

/**
 *
 * @author medine taş
 */
public class Hesap_makinesi {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner input = new Scanner(System.in);
       System.out.println("Hesaplamak istediğiniz sayıları giriniz: ");
       int sayı1= input.nextInt();
       int sayı2= input.nextInt();
       System.out.println("Yapmak istediğiniz işlemi seçiniz: ");
       String sonuç = input.next();
       switch (sonuç){
           case "+" : System.out.println("toplam: " + (sayı1+sayı2)); 
             break;
           case "-" : System.out.println("fark: " + (sayı1-sayı2)); 
              break;
           case "*" : System.out.println("çarpım: " + (sayı1*sayı2)); 
             break;
           case "/" : System.out.println("bölüm: " + (sayı1/sayı2));
             break;
              default :System.out.println("Yanlış operatör girdiniz!");
       }
         if (sonuç.equals("+")) {
          System.out.println("toplam: " + (sayı1 + sayı2));
         } else if (sonuç.equals("-")) {
         System.out.println("fark: " + (sayı1 - sayı2));
         } else if (sonuç.equals("*")) {
        System.out.println("çarpım: " + (sayı1 * sayı2));
        } else if (sonuç.equals("/")) {
        if (sayı2 == 0) {
        System.out.println("Sıfıra bölünemez!");
        } else {
        System.out.println("bölüm: " + (sayı1 / sayı2));
    }
         } else {
        System.out.println("Yanlış operatör girdiniz!");
}
           
       
       
    }
    
}
