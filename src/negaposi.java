
import java.util.Scanner;

public class negaposi {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int num,
            positivo = 0,
            negativo = 0,
            zero = 0;

        System.out.print("Insira o primeiro valor: ");
        num = input.nextInt();
        if (num > 0) {
            positivo = positivo + 1;

        }
        if (num < 0) {
            negativo = negativo + 1;

        }
        if (num == 0) {
            negativo = negativo + 1;

        }

        System.out.print("Digite o segundo valor: ");
        num = input.nextInt();

        if (num > 0) {
            positivo = positivo + 1;

        }
        if (num < 0) {
            negativo = negativo + 1;

        }
        if (num == 0) {
            zero = zero + 1;
        }

        System.out.print("Digite o terceiro: ");
        num = input.nextInt();

        if (num > 0) {
            positivo = positivo + 1;

        }
        if (num < 0) {
            negativo = negativo + 1;

        }
        if (num == 0) {
            zero = zero + 1;

        }

        System.out.print("digite o quarto: ");
        num = input.nextInt();

        if (num > 0) {
            positivo = positivo + 1;

        }
        if (num < 0) {
            negativo = negativo + 1;

        }
        if (num == 0) {
            zero = zero + 1;

        }

        System.out.print("Digite o quinto: ");
        num = input.nextInt();
        if (num > 0) {
            positivo = positivo + 1;

        }
        if (num < 0) {
            negativo = negativo + 1;

        }
        if (num == 0) {
            zero = zero + 1;

        }

        System.out.printf("Tem %d números positivos\nTem %d números negativos\nTem %d zeros", positivo, negativo, zero);

        input.close();
    }
}
