import java.util.Scanner;

public class AcessoPermitido {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);


        System.out.println("Digite sua senha ");
        String senha = scanner.next();



        if(senha.equals("Vitor")) { 
            
            System.out.println("Senha certa");
        }else{
            System.out.println("Senha errada");
        }

        System.out.println("Digite sua idade: ");
        int IdadeMinima = scanner.nextInt();
        scanner.close();


        if(IdadeMinima >= 18 ){
            System.out.println("Vc pode usar esse sistema");
        }else{
            System.out.println("Vaza daqui rpz");
        }
       
    }
}
