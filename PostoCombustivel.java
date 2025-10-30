import java.util.Scanner;

public class PostoCombustivel {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Preços por litro
        double PrecoAlcool = 1.90;
        double PrecoGasolina = 2.50;
        double desconto = 0;
        double valorSemDesconto, valorComDesconto;

        // Entradas
        System.out.println("=== POSTO DE COMBUSTÍVEL ===");
        System.out.print("Informe o tipo de Combustível (A-Álcool, G-Gasolina): ");
        String tipo = input.nextLine().trim().toUpperCase();

        System.out.print("Informe a quantidade de litros: ");
        double litros = input.nextDouble();

        if (tipo.equals("A")) {
            if (litros <= 20)
                desconto = 0.03;
            else
                desconto = 0.05;

            valorSemDesconto = litros * PrecoAlcool;
            valorComDesconto = valorSemDesconto - (valorSemDesconto * desconto);

            System.out.println("\n=== NOTA DE COMPRA ===");
            System.out.printf("Combustível: Álcool%n");
            System.out.printf("Quantidade: %.2f litros%n", litros);
            System.out.printf("Preço por litro: R$ %.2f%n", PrecoAlcool);
            System.out.printf("Desconto aplicado: %.0f%%%n", desconto * 100);
            System.out.printf("Valor total a pagar: R$ %.2f%n", valorComDesconto);
        }
        else if (tipo.equals("G")) {
            if (litros <= 20)
                desconto = 0.04;
            else
                desconto = 0.06;

            valorSemDesconto = litros * PrecoGasolina;
            valorComDesconto = valorSemDesconto - (valorSemDesconto * desconto);

            System.out.println("\n=== NOTA DE COMPRA ===");
            System.out.printf("Combustível: Gasolina%n");
            System.out.printf("Quantidade: %.2f litros%n", litros);
            System.out.printf("Preço por litro: R$ %.2f%n", PrecoGasolina);
            System.out.printf("Desconto aplicado: %.0f%%%n", desconto * 100);
            System.out.printf("Valor total a pagar: R$ %.2f%n", valorComDesconto);
        }
        else {
            System.out.println("Tipo de combustível inválido! Use 'A' para Álcool ou 'G' para Gasolina.");
        }

        input.close();
    }
}
