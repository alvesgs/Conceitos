import java.util.Scanner;

public class IdadeMinima {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.println("Digite sua idade: ");
        int IdadeMinima = scanner.nextInt();
        scanner.close();


        if(IdadeMinima <= 16 ){
            System.out.println("Vc nao pode votar ainda paizao");
        }else{
            System.out.println("Pode votar de boa");
        }
    }
}
