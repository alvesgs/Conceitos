import java.util.Scanner;

public class MaiorNumero {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite o primeiro numero inteiro: ");
        int numero1 = scanner.nextInt();
        scanner.close();


        System.out.println("Digite o segundo numero inteiro: ");
        int numero2 = scanner.nextInt();
        scanner.close();


        if (numero1 > numero2){
            System.out.println("O numero maior e: " + numero1);
        }else{
            System.out.println("O numero maior e o: " + numero2);
        }

}
}