/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package numeros2;

/**
 *
 * @author 32616684
 */
public class Numeros2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        int totalMult2 = 0, totalMult3 = 0, totalMult5 = 0;
        
        for (int a = 1; a <= 1000; a++) {
            if (a % 2 == 0) totalMult2++;
            if (a % 3 == 0) totalMult3++;
            if (a % 5 == 0) totalMult5++;
        }

        System.out.println("A quantidade de múltiplos de 2 entre 1 e 1000 é: " + totalMult2);
        System.out.println("A quantidade de múltiplos de 3 entre 1 e 1000 é: " + totalMult3);
        System.out.println("A quantidade de múltiplos de 5 entre 1 e 1000 é: " + totalMult5);
    }   
}
