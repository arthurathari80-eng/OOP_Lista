package listaDeExerciciosOrientacaoObjetos.exercicio3.program;

import listaDeExerciciosOrientacaoObjetos.exercicio3.calcularArea.CalcularArea;

import java.util.Scanner;

public class Program {
    static void main() {
        Scanner sc = new Scanner(System.in);

        CalcularArea area = new CalcularArea();

        System.out.print("Insira a base: ");
        area.base = sc.nextDouble();
        System.out.print("Insira a altura: ");
        area.height = sc.nextDouble();

        area.retangulo();
    }
}
