import java.util.Scanner;


public class Calculadora {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Bem-vindo á Calculadora!");
        System.out.println("Por favor, selecione uma operação: ");
        System.out.println("1 - Soma");
        System.out.println("2 - Subtração");
        System.out.println("3 - Multiplicação");
        System.out.println("4 - Divisão");

        int escolha = sc.nextInt();
        System.out.println("Digite dois números:");

        double num1 = sc.nextDouble();
        double num2 = sc.nextDouble();
        double resultado = 0;

        switch (escolha) {
            case 1:
                resultado = num1 + num2;
                System.out.println("Resultado: " + resultado);
                break;
            case 2:
                resultado = num1 - num2;
                System.out.println("Resultado: " + resultado);
                break;
            case 3:
                resultado = num1 * num2;
                System.out.println("Resultado: " + resultado);
                break;
            case 4:
                if (num2 !=0) {
                    resultado = num1 / num2;
                    System.out.println("Resultado: " + resultado);

                } else {
                    System.out.println("Não é possível dividir por zero.");
                }
                break;
            default:
                System.out.println("Opção inválida.");
                break;
            }

        }
    }
