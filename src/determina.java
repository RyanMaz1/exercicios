import java.util.Scanner;

public class determina {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        int x;

        System.out.print("Insira um valor inteiro: ");
        x = input.nextInt();

        if (x % 2 == 0) {
            System.out.printf("O Número %d é par.\n", x);
            
        }if (x % 2 != 0) {
            System.out.printf("O número %d é ímpar.\n", x);
            
        }

        input.close();
    }
}
