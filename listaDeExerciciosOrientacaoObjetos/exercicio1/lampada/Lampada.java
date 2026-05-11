package listaDeExerciciosOrientacaoObjetos.exercicio1.lampada;

public class Lampada {
    boolean on;

    public void setOn() {
        on = true;
    }

    public void setOff() {
        on = false;
    }

    public String checarEstado() {
        if (on == true) {
            return "acesa";
        } else {
            return "apagada";
        }
    }
}