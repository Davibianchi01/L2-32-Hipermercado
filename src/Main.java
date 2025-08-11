import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Tipos de carne:");
        System.out.println("1 - File Duplo");
        System.out.println("2 - Alcatra");
        System.out.println("3 - Picanha");

        System.out.print("Escolha o tipo (1-3): ");
        int tipo = sc.nextInt();

        System.out.print("Quantidade (Kg): ");
        double quantidade = sc.nextDouble();

        System.out.print("Pagamento no cartão Tabajara? (S/N): ");
        char cartao = sc.next().toUpperCase().charAt(0);

        String nomeCarne;
        double precoKg;

        switch (tipo) {
            case 1:
                nomeCarne = "File Duplo";
                precoKg = (quantidade <= 5) ? 4.90 : 5.80;
                break;
            case 2:
                nomeCarne = "Alcatra";
                precoKg = (quantidade <= 5) ? 5.90 : 6.80;
                break;
            case 3:
                nomeCarne = "Picanha";
                precoKg = (quantidade <= 5) ? 6.90 : 7.80;
                break;
            default:
                System.out.println("Opção inválida.");
                return;
        }

        double total = quantidade * precoKg;
        double desconto = (cartao == 'S') ? total * 0.05 : 0;
        double valorFinal = total - desconto;

        System.out.println("\n----- CUPOM FISCAL -----");
        System.out.printf("Carne: %s%n", nomeCarne);
        System.out.printf("Quantidade: %.2f Kg%n", quantidade);
        System.out.printf("Preço total: R$ %.2f%n", total);
        System.out.printf("Pagamento: %s%n", (cartao == 'S') ? "Cartão Tabajara" : "Outro");
        System.out.printf("Desconto: R$ %.2f%n", desconto);
        System.out.printf("Valor a pagar: R$ %.2f%n", valorFinal);
    }
}