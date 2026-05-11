package listaDeExerciciosOrientacaoObjetos.exercicio5.contaBancaria;

import java.util.Scanner;
import java.util.Random;

public class ContaBancaria {
    Random random = new Random();
    public String titular;
    public int saldo = random.nextInt(9000);

    public void deposit() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Insira o valor que deseja depositar: ");
        double deposit = sc.nextDouble();
        saldo += deposit;
        System.out.println("R$" + deposit + " foram depositados, seu saldo agora é: " + saldo);
    }

    public void withdraw() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Insira o valor que deseja sacar: ");
        double withdraw = sc.nextDouble();
        if (withdraw <= saldo) {
            saldo -= withdraw;
            System.out.println("R$" + withdraw + " foram sacados, seu saldo agora é: " + saldo);
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }
}
