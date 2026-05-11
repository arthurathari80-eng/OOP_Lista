package listaDeExerciciosOrientacaoObjetos.exercicio6.student;

import listaDeExerciciosOrientacaoObjetos.exercicio6.program.Program;

public class Student {
    public String nome;
    public String matricula;
    public double[] notas = new double[3];

    public double calcularMedia() {
        double soma = 0;
        for (double nota : notas) {
            soma += nota;
        }
        return soma / notas.length;
    }

    public String verificarSituacao() {
        double media = calcularMedia();

        if (media >= 7.0) {
            return "Aprovado";
        } else {
            return "Reprovado";
        }
    }
}
