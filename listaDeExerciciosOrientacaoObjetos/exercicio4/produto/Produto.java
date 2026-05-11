package listaDeExerciciosOrientacaoObjetos.exercicio4.produto;

public class Produto {
    public String name;
    public double price;
    public int stockQuantity;
    public void exibirResumo() {
        System.out.println("Nome do produto: " + name +
                "\nValor do produto: " + price +
                "\nQuantidade: " + stockQuantity +
                "\nPreço total: " + price*stockQuantity);
    }
}
