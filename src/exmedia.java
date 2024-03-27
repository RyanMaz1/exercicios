import java.util.Scanner;

public class exmedia {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        int x,
            y,
            z,
            soma,
            media,
            produto;

        System.out.println("Insira o primeiro valor: ");
        x = input.nextInt();

        System.out.println("O segundo valor: ");
        y = input.nextInt();

        System.out.println("Terceiro valor: ");
        z = input.nextInt();

        soma = x + y + z;
        media = x + y + z / 3;
        produto = x * y * z;

        System.out.printf("A soma é igual %d.\nA média é igual a %d.\nO produto é igual a %d.\n",soma, media, produto);

        //menor

        System.out.println("Compração e menores números: ");

        if (x < y) {
            System.out.printf("%d < %d\n", x, y);
            
        }if (x < z) {
            System.out.printf("%d < %d\n", x, z);

        }if (y < x) {
            System.out.printf("%d < %d\n", y, x);
            
        }if (y < z) {
            System.out.printf("%d < %d\n", y, z);
            
        }if (z < x) {
            System.out.printf("%d < %d\n", z, x);
            
        }if (z < y) {
            System.out.printf("%d < %d\n", z, y);
            
        }

        //Maior

        System.out.println("Compração dos números maiores: ");

        if (x > y) {
            System.out.printf("%d > %d\n", x, y);
            
        }if (x > z) {
            System.out.printf("%d > %d\n", x, z);
            
        }if (y > x) {
            System.out.printf("%d > %d\n", y, x);
            
        }if (y > z) {
            System.out.printf("%d > %d\n", y, z);
            
        }if (z > x) {
            System.out.printf("%d > %d\n", z, x);
            
        }if (z > y) {
            System.out.printf("%d > %d\n", z, y);
            
        }

        input.close();

    }
}
