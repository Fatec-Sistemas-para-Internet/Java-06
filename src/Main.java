import java.util.Objects;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        Double n1, n2;
        boolean out = false;

        do {
            System.out.println("==BEM VINDO A CALCULADORA==");
            System.out.println("===========================");
            System.out.println("Digite os valores de N1 e N2: ");
            System.out.print("N1: ");
            n1 = scan.nextDouble();
            System.out.print("N2: ");
            n2 = scan.nextDouble();

            Calculadora calc = new Calculadora(n1, n2);

            System.out.println("===========================");
            System.out.println("Digite a operação desejada:");
            System.out.println("1 - Soma");
            System.out.println("2 - Subtração");
            System.out.println("3 - Multiplicação");
            System.out.println("4 - Divisão");

            System.out.println();
            System.out.print("Opção: ");

            byte op = scan.nextByte();

            switch (op) {
                case 1:
                    System.out.println("Resultado: " + calc.somar());
                    break;

                case 2:
                    System.out.println("Resultado: " + calc.subtrair());

                    break;

                case 3:
                    System.out.println("Resultado: " + calc.multiplicar());
                    break;

                case 4:
                    System.out.println("Resultado: " + calc.dividir());
                    break;

                default:
                    System.out.println("⚠️ Digite valores somente entre 1 e 4!");
            }

            System.out.println("Deseja continuar? (y, n): ");
            String input = scan.next();
            if(Objects.equals(input, "y")) {
                out = true;
            }

        }while(out);
    }
}