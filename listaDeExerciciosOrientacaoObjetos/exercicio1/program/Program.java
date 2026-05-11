package listaDeExerciciosOrientacaoObjetos.exercicio1.program;

import listaDeExerciciosOrientacaoObjetos.exercicio1.lampada.Lampada;

import java.util.Scanner;

public class Program {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Lampada myLamp = new Lampada();

        System.out.println("Insira o estado da lâmpada");
        System.out.println("Digite 1 para LIGAR ou 0 para DESLIGAR:");

        int choice = sc.nextInt();

        if (choice == 1) {
            myLamp.setOn();
        } else if (choice == 0) {
            myLamp.setOff();
        } else {
            System.out.println("Inserção inválida.");
        }

        System.out.println("Estado atual: A lâmpada está " + myLamp.checarEstado());

        sc.close();
    }
}