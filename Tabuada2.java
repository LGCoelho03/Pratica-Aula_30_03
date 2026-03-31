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
public class Tabuada2 {
    public static void main(String[] args) {
        
        for (int i = 1; i <=10; i++){
        System.out.println("Tabuada do "+ i + ":");
        
        for(int b = 1; b <=10; b++){
            int operacao = i * b;
            System.out.println(i + " * "+ b + " = " + operacao);
        }}       
    }
}

