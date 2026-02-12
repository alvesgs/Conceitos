import java.util.Scanner;

public class Intervalo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        
        System.out.println("Digite sua idade: ");
        int numero = scanner.nextInt();
        scanner.close();

        if (numero < 10){
            System.out.println("Esse numero n esta entre 10 e 100!");
        }else{
            System.out.println("Esse numero esta entre 10 e 100");
        }
}
 }
    
