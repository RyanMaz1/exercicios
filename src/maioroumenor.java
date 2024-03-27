import java.util.Scanner;

public class maioroumenor {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int x,
            y;

        System.out.println("Insira o primeiro valor: ");
        x = input.nextInt();

        System.out.println("Insira o segundo valor: ");
        y = input.nextInt();

        if (x > y) {
            System.out.printf("%d é maior", x);
    
        }if (x < y) {
            System.out.printf("%d é maior", y);

        }if (x == y) {
            System.out.println("Os números são iguais.");
            
        }

        input.close();
        
    }
}
