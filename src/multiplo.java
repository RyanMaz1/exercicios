import java.util.Scanner;

public class multiplo {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        int x,
            y,
            z;

        System.out.print("Digite um valor inteiro: ");
        x = input.nextInt();

        System.out.print("Digite o segundo valor: ");
        y = input.nextInt();

        z = x % y;

        if (z  == 0) {
            System.out.printf("%d é múltiplo de %d = %d", x, y, z);
            
        }if (z  != 0) {
            System.out.printf("%d não é múltiplo de %d", x, y);
            
        }

        input.close();

    }
}
