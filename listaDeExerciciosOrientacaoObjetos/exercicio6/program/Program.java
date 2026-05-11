package listaDeExerciciosOrientacaoObjetos.exercicio6.program;

import listaDeExerciciosOrientacaoObjetos.exercicio6.student.Student;
import java.util.Scanner;

public class Program {
    static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        Student student1 = new Student();

        System.out.print("Nome do aluno: ");
        student1.nome = teclado.nextLine();

        System.out.print("Matrícula: ");
        student1.matricula = teclado.nextLine();

        for (int i = 0; i < 3; i++) {
            System.out.print("Digite a nota " + (i + 1) + ": ");
            student1.notas[i] = teclado.nextDouble();
        }

        System.out.println("\n--- Resultado ---");
        System.out.println("Aluno: " + student1.nome);
        System.out.println("Média: " + student1.calcularMedia());
        System.out.println("Situação: " + student1.verificarSituacao());

        teclado.close();
    }
}
