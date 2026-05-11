package listaDeExerciciosOrientacaoObjetos.exercicio4.program;

import listaDeExerciciosOrientacaoObjetos.exercicio4.produto.Produto;

import java.util.Scanner;

public class Program {
    static void main() {
        Scanner sc = new Scanner(System.in);

        Produto product = new Produto();

        System.out.print("Insira o nome do produto: ");
        product.name = sc.nextLine();
        System.out.print("Insira o preço do produto: ");
        product.price = sc.nextDouble();
        System.out.print("Insira a quantidade do produto: ");
        product.stockQuantity = sc.nextInt();

        product.exibirResumo();
    }
}
