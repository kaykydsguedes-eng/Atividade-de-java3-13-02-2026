/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */
package com.mycompany.atividade31205;

/**
 *
 * @author kayky
 */
import java.util.InputMismatchException;
import java.util.Scanner;

public class Atividade31205 {

    public static void main(String[] args) {

        Scanner scan = new Scanner(System.in);

        System.out.println("Digite um dia da semana");
        try {
            int day = scan.nextInt();
            switch (day) {
                case 1:
                    System.out.println("Domigo");
                    break;
                case 2:
                    System.out.println("Segunmda");
                    break;
                case 3:
                    System.out.println("Terça");
                    break;
                case 4:
                    System.out.println("Quarta");
                    break;
                case 5:
                    System.out.println("Quinta");
                    break;
                case 6:
                    System.out.println("sexta");
                    break;
                case 7:
                    System.out.println("Sabado");
                    break;
                default:
                    System.out.println("Numero invalido");
            }
        } catch (InputMismatchException e) {
            System.out.println("Caracter invalido");
        } finally {
            scan.close();
        }
    }
}
