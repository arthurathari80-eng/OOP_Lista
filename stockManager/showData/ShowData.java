package stockManager.showData;

import java.util.Scanner;

public class ShowData {
    Scanner sc = new Scanner(System.in);
    public String name;
    public double price;
    public int quantityInStock;

    public String TotalValueInStock() {
        return "Nome do produto: " + name + ", R$" + price + ", " + quantityInStock + " unidades, Total: R$" + price * quantityInStock;
    }

    public void AddProducts(int quantity) {
        quantityInStock += quantity;
    }

    public void RemoveProducts(int quantity) {
        quantityInStock -= quantity;
    }
}
