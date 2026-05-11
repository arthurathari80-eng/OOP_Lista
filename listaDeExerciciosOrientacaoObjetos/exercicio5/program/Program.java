package listaDeExerciciosOrientacaoObjetos.exercicio5.program;

import java.util.Scanner;


import listaDeExerciciosOrientacaoObjetos.exercicio5.contaBancaria.ContaBancaria;

public class Program {
    static void main() {
        Scanner sc = new Scanner(System.in);
        Scanner sc2 = new Scanner(System.in);

        ContaBancaria action = new ContaBancaria();

        System.out.print("BANCO MONTEMOR" +
                "\n------------------------------" +
                "\n Insira seu nome para prosseguir: ");
        action.titular = sc.nextLine();

        System.out.println("BANCO MONTEMOR" +
                "\n------------------------------" +
                "\n Seja bem-vindo(a) ao banco Montemor " + action.titular + ", seu saldo é: R$" + action.saldo);

        System.out.println("BANCO MONTEMOR" +
                "\n------------------------------" +
                "\n Escolha uma dessas ações:" +
                "\n Depositar" +
                "\n Sacar" +
                "\n------------------------------");
        String answer = sc.nextLine();

        if (answer.equalsIgnoreCase("Depositar")) {
            action.deposit();
        } else if (answer.equalsIgnoreCase("Sacar")) {
            action.withdraw();
        } else {
            System.out.println("Insira uma ação válida.");
        }
    }
}
