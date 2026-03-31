import java.util.Scanner;

public class Exercicio05 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double valorTotal, valorFinal;
        double desconto;

        System.out.print("Valor total das compras --> ");
        valorTotal = sc.nextDouble();

        if(valorTotal > 1000) {
            desconto = valorTotal * 15 / 100;
        }
        else {
            desconto = valorTotal * 8 / 100;
        }
        valorFinal = valorTotal - desconto;
        System.out.println("Valor final a pagar: R$ " + valorFinal);
        System.out.println("Valor do desconto: R$ " + desconto);
    }
}
