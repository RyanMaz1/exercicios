import java.util.Scanner;

public class maioroumenor5 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int a,
            b,
            c,
            d,
            e,
            maior,
            menor;

        System.out.print("Escreva o primeiro valor: ");
        a = input.nextInt();

        System.out.print("Escreva o segundo valor: ");
        b = input.nextInt();

        System.out.print("Escreva o terceiro valor: ");
        c = input.nextInt();

        System.out.print("Escreva o quarto valor: ");
        d = input.nextInt();

        System.out.print("Escreva o quinto valor: ");
        e = input.nextInt();

        menor = a;
        maior = a;

        if (b < menor) {
            menor = b;
            
        }if (c < menor) {
            menor = c;

        }if (d< menor) {
            menor = d;
            
        }if (e < menor) {
            menor = e;
            
        }if (b > maior) {
            maior = b;
            
        }if (c > maior) {
            maior = c;
            
        }if (d > maior) {
            maior = d;
            
        }if (e > maior) {
            maior = e;
            
        }
    
        System.out.printf("O menor numero é: %d\n", menor);

        System.out.printf("O maior número é: %d", maior);

        input.close();

    }
}
