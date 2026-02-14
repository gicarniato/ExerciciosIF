import java.util.Scanner;

public class DescontoLoja {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor da compra: ");
        double valor = sc.nextDouble();

        System.out.print("É cliente associado? (sim/nao): ");
        String associado = sc.next();

        System.out.print("Pagamento no PIX? (sim/nao): ");
        String pix = sc.next();

        double desconto = 0;

        // Desconto por faixa de valor
        if (valor <= 100) {
            desconto = 0;
        } 
        else if (valor <= 300) {
            desconto = 10;
        } 
        else if (valor <= 600) {
            desconto = 15;
        } 
        else {
            desconto = 20;
        }

        // Descontos extras
        if (associado.equalsIgnoreCase("sim")) {
            desconto += 5;
        }

        if (pix.equalsIgnoreCase("sim")) {
            desconto += 3;
        }

        // Cálculo final
        double valorDesconto = valor * (desconto / 100);
        double valorFinal = valor - valorDesconto;

        System.out.println("Desconto total: " + desconto + "%");
        System.out.println("Valor final: R$ " + valorFinal);

        sc.close();
    }
}