import java.util.Scanner;

public class digitanum {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        int numero;

        System.out.print("Digite um valor de cinco digitos: ");
        numero = input.nextInt();

        int a = numero / 10000;
        int b = (numero / 1000) % 10;
        int c = (numero / 100) % 10;
        int d = (numero / 10) % 10;
        int e = numero % 10;

        System.out.printf("%d   %d   %d   %d   %d%n", a, b, c, d, e);

        input.close();
    }
}
