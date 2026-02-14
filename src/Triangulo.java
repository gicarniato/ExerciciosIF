import java.util.Scanner;

public class Triangulo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro lado: ");
        double a = sc.nextDouble();

        System.out.print("Digite o segundo lado: ");
        double b = sc.nextDouble();

        System.out.print("Digite o terceiro lado: ");
        double c = sc.nextDouble();

        // Verifica se forma triângulo
        if (a + b > c && a + c > b && b + c > a) {

            System.out.println("Forma um triângulo!");

            // Tipo do triângulo
            if (a == b && b == c) {
                System.out.println("Triângulo Equilátero");
            } 
            else if (a == b || a == c || b == c) {
                System.out.println("Triângulo Isósceles");
            } 
            else {
                System.out.println("Triângulo Escaleno");
            }

        } else {
            System.out.println("Os valores não formam um triângulo.");
        }

        sc.close();
    }
}