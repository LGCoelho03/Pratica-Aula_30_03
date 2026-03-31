/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lista02.atividade01;

import java.util.Scanner;

/**
 *
 * @author 32616684
 */
public class Tabuada1 {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int a, b, operacao;
        
        System.out.println("Digite um valor: ");
        a = sc.nextInt();
        
        System.out.println("Tabuada do "+ a + ":");
        for(b = 1; b <=10; b++){
            operacao = a * b;
            System.out.println(a + " * "+ b + " = " + operacao);
        }       
    }
}
