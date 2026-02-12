import java.util.Scanner;

public class CalculoMedio {
    public static void main(String[] args) {
         Scanner scanner = new Scanner(System.in);


       System.out.println("Digite o primeiro numero: ");
        int numero1 = scanner.nextInt();


        System.out.println("Digite o segundo numero: ");
        int numero2 = scanner.nextInt();


        System.out.println("Digite o segundo numero: ");
        int numero3 = scanner.nextInt();


        int soma = numero1 + numero2 + numero3;
        int media = soma / 3;


        System.out.println("A media aritimetica e: " + media);

        scanner.close();

    }
}
