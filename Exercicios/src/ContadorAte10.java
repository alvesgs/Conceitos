import java.util.Scanner;
public class ContadorAte10 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int soma = 0;
        int num = 0;

        System.out.println("Digite um numero: ");
        num = scanner.nextInt();

        while (num >= 0) {
            soma = num + soma;
            System.out.println("Digite outro numero: ");
            num = scanner.nextInt();
        }
System.out.println("Soma dos numeros posititvos: " + soma);


scanner.close();
}

}

    

