import java.util.Scanner;

public class calc {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int x,
            y,
            soma,
            produto,
            diferenca,
            divisao;
        
        System.out.print("Insira o primeiro valor: ");
            x = input.nextInt();

        System.out.print("Segundo valor: ");
        y = input.nextInt();

        soma = x + y;
        produto = x * y;
        diferenca = x - y;
        divisao = x/y;

        System.out.printf("A soma é igual a %d.\no produto é igual a %d.\nA diferença é igual a %d.\nA divisão é igual a %d",soma,produto,diferenca,divisao);

        input.close();

    }

}
