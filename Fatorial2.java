/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package fatorial2;
import java.util.Scanner;
/**
 *
 * @author 32616684
 */
public class Fatorial2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Informe um número: ");
        int a = sc.nextInt();
        
        long fatorial = 1;

        for (int i = 1; i <= a; i++) {
            fatorial = fatorial * i;
        }

        System.out.println(a + "! = " + fatorial);
    }
}