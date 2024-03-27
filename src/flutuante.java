import java.util.Scanner;

public class flutuante {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int raio;

        System.out.print("Entre com o valor do raio :");
        raio = input.nextInt();

        System.out.printf("Diâmetro = %d%n", 2 * raio);
        System.out.printf("Circunfêrencia = %f%n ", 2 * Math.PI * raio);
        System.out.printf("Área = %f%n", Math.PI * (raio * raio));

        input.close();

    }
}
