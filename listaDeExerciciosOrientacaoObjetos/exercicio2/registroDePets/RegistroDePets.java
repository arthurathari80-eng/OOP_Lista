package listaDeExerciciosOrientacaoObjetos.exercicio2.registroDePets;

import listaDeExerciciosOrientacaoObjetos.exercicio2.program.Program;

import java.util.Scanner;

public class RegistroDePets {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Program dog1 = new Program();
        System.out.print("Insira o nome do 1° cachorro: ");
        dog1.name = sc.nextLine();
        System.out.print("Insira a raça do 1° cachorro: ");
        dog1.race = sc.nextLine();
        System.out.print("Insira a idade do 1° cachorro: ");
        dog1.age = sc.nextInt();

        Scanner sc2 = new Scanner(System.in);

        Program dog2 = new Program();
        System.out.print("Insira o nome do 2° cachorro: ");
        dog2.name = sc2.nextLine();
        System.out.print("Insira a raça do 2° cachorro: ");
        dog2.race = sc2.nextLine();
        System.out.print("Insira a idade do 2° cachorro: ");
        dog2.age = sc2.nextInt();

        dog1.latir();
        dog2.latir();
    }
}
