import java.util.Locale;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        boolean repeticao = true;

        while (repeticao) {
            System.out.println(" ----- CALCULADORA SIMPLES ----- ");
            System.out.println("1 - Adição");
            System.out.println("2 - Subtração");
            System.out.println("3 - Multiplicação");
            System.out.println("4 - Divisão");
            System.out.println("0 - Sair");
            System.out.println("Qual opção deseja?");
            int opcao = sc.nextInt();

            if (opcao < 0 || opcao > 4) {
                System.out.println("Opção inválida!");
                System.out.println("Tente novamente!");
            }
            
            double num1 = 0;
            double num2 = 0;
            double resultado = 0;

            switch (opcao) {
                case 0:
                    System.out.println("--SAIR--");
                    System.out.println("Saindo do programa...");
                break;

                case 1:
                    System.out.println("--ADIÇÃO--");
                    System.out.println("Digite o 1º número:");
                    num1 = sc.nextDouble();
                    System.out.println("Digite o 2º número:");
                    num2 = sc.nextDouble();
                    resultado = num1 + num2;
                    System.out.printf("O resultado da adição é: %.2f\n", resultado);
                    break;

                case 2:
                    System.out.println("--SUBTRAÇÃO--");
                    System.out.println("Digite o 1º número:");
                    num1 = sc.nextDouble();
                    System.out.println("Digite o 2º número:");
                    num2 = sc.nextDouble();
                    resultado = num1 - num2;
                    System.out.printf("O resultado da subtração é: %.2f\n", resultado);
                    break;

                case 3:
                    System.out.println("--MULTIPLICAÇÃO--");
                    System.out.println("Digite o 1º número:");
                    num1 = sc.nextDouble();
                    System.out.println("Digite o 2º número:");
                    num2 = sc.nextDouble();
                    resultado = num1 * num2;
                    System.out.printf("O resultado da multiplicação é: %.2f\n", resultado);
                    break;

                case 4:
                    System.out.println("--DIVISÃO--");
                    System.out.println("Digite o 1º número:");
                    num1 = sc.nextDouble();
                    System.out.println("Digite o 2º número:");
                    num2 = sc.nextDouble();
                    resultado = num1 / num2;
                    System.out.printf("O resultado da divisão é: %.2f\n", resultado);
                    break;
                default:
                    System.out.println("Nenhuma operação selecionada!");
                    break;
            }

            boolean voltaMenu = true;
            while (voltaMenu) {
                System.out.println("Deseja voltar ao MENU DE OPERAÇÕES?");
                System.out.println("1 - Sim");
                System.out.println("2 - Não");
                int opcaoVoltar = sc.nextInt();


                if (opcaoVoltar < 1 || opcaoVoltar > 2) {
                    System.out.println("Opção inválida!");
                } else if (opcaoVoltar == 1) {
                    System.out.println("Retornando...");
                    voltaMenu = false;

                } else {
                    System.out.println("Programa finalizado.");
                    voltaMenu = false;
                    repeticao = false;
                }
            }
        }
        sc.close();
    }
}