package stockManager.main;

import java.util.Scanner;
import stockManager.showData.ShowData;

public class Main {
    static void main() {
        int quantity;

        Scanner sc = new Scanner(System.in);
        ShowData showData = new ShowData();
        System.out.print("Insira as informações do produto" +
                "\n Nome: ");
        showData.name = sc.nextLine();
        System.out.print("Preço: ");
        showData.price = sc.nextDouble();

        System.out.print("Quantidade em estoque: ");
        showData.quantityInStock = sc.nextInt();

        System.out.println(showData.TotalValueInStock());

        System.out.print("Insira o número de produtos a serem adicionados no estoque: ");
        quantity = sc.nextInt();
        showData.AddProducts(quantity);
        System.out.println(showData.TotalValueInStock());

        System.out.print("Insira o número de produtos a serem removidos do estoque: ");
        quantity = sc.nextInt();
        showData.RemoveProducts(quantity);
        System.out.println(showData.TotalValueInStock());
    }
}
