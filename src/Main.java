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
                System.out.println("Tente novamente");
                System.out.println("Tente novamente");
            }


            switch (opcao) {
                case 1:
                    System.out.println("Sua escolha foi ADIÇÃO, Deseja prosseguir? (S/N)");
                    sc.nextLine();
                    String prosseguir = sc.nextLine().toUpperCase();
                    if (prosseguir.equalsIgnoreCase("S")) {
                        System.out.println("Digite o 1º número:");
                        double num1 = sc.nextDouble();
                        System.out.println("Digite o 2º número:");
                        double num2 = sc.nextDouble();
                        double resultado = num1 + num2;
                        System.out.printf("O resultado da adição é: %.2f\n", resultado);


                    } else {
                        System.out.println("Operação finalizada");
                    }
                    break;

                case 2:
                    System.out.println("Sua escolha foi SUBTRAÇÃO, Deseja prosseguir? (S/N)");
                    sc.nextLine();
                    prosseguir = sc.nextLine().toUpperCase();
                    if (prosseguir.equalsIgnoreCase("S")) {
                        System.out.println("Digite o 1º número:");
                        double num1 = sc.nextDouble();
                        System.out.println("Digite o 2º número:");
                        double num2 = sc.nextDouble();
                        double resultado = num1 - num2;
                        System.out.printf("O resultado da subtração é: %.2f\n", resultado);

                    } else {
                        System.out.println("Operação finalizada");
                    }
                    break;
                case 3:
                    System.out.println("Sua escolha foi MULTIPLICAÇÃO, Deseja prosseguir? (S/N)");
                    sc.nextLine();
                    prosseguir = sc.nextLine().toUpperCase();
                    if (prosseguir.equalsIgnoreCase("S")) {
                        System.out.println("Digite o 1º número:");
                        double num1 = sc.nextDouble();
                        System.out.println("Digite o 2º número:");
                        double num2 = sc.nextDouble();
                        double resultado = num1 * num2;
                        System.out.printf("O resultado da multiplicação é: %.2f\n", resultado);

                    } else {
                        System.out.println("Operação finalizada");
                    }
                    break;
            }

            System.out.println("Deseja voltar ao MENU DE OPERAÇÕES? (S/N)");
            String opcaoVoltar = sc.nextLine().toUpperCase();
            sc.nextLine();

            if (opcaoVoltar.equals("N")) {
                repeticao = false;
                System.out.println("Programa finalizado.");
            }
        }

        sc.close();
    }
}