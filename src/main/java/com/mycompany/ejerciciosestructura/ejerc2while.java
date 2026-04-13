/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciosestructura;

/**
 *
 * @author HP
 */
public class ejerc2while {
    
    
//sumar numeros del 1 al 3
 
    public static void main(String[] args) {
        int i = 1;
        int suma = 0;

        while (i <= 3) {
            suma = suma + i;
            i++;
        }

        System.out.println("Resultado: " + suma);
    }
}

