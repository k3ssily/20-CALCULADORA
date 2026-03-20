import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int opcao = -1; // corrigido

        while (opcao != 0) {

            System.out.println("1 - Somar dois números");
            System.out.println("2 - Subtrair dois números");
            System.out.println("3 - Multiplicar dois números");
            System.out.println("4 - Dividir dois números");
            System.out.println("0 - Sair");
            opcao = sc.nextInt();

            switch (opcao) {

                case 1:
                    System.out.print("Digite o primeiro número: ");
                    double n1 = sc.nextDouble();

                    System.out.print("Digite o segundo número: ");
                    double n2 = sc.nextDouble();

                    System.out.println("Resultado: " + (n1 + n2));
                    break;

                case 2:
                    System.out.print("Digite o primeiro número: ");
                    n1 = sc.nextDouble();

                    System.out.print("Digite o segundo número: ");
                    n2 = sc.nextDouble();

                    System.out.println("Resultado: " + (n1 - n2));
                    break;

                case 3:
                    System.out.print("Digite o primeiro número: ");
                    n1 = sc.nextDouble();

                    System.out.print("Digite o segundo número: ");
                    n2 = sc.nextDouble();

                    System.out.println("Resultado: " + (n1 * n2));
                    break;

                case 4:
                    System.out.print("Digite o primeiro número: ");
                    n1 = sc.nextDouble();

                    System.out.print("Digite o segundo número: ");
                    n2 = sc.nextDouble();

                    if (n2 != 0) {
                        System.out.println("Resultado: " + (n1 / n2));
                    } else {
                        System.out.println("Erro: divisão por zero!");
                    }
                    break; 

                case 0:
                    System.out.println("Sair");
                    break;

                default:
                    System.out.println("Opção inválida!");
            }
        }

        sc.close();
    }
}