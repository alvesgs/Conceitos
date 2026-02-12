import java.util.Scanner;
public class ClassificacaoDeNota {

public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("Digite sua nota:  ");
        int nota = scanner.nextInt();



    switch (nota){

         case 0:
        System.out.println("insuficiente");
        break;

        case 1:
        System.out.println("insuficiente");
        break;

        case 2:
        System.out.println("insuficiente");
        break;

        case 3:
        System.out.println("insuficiente");
        break;

        case 4:
        System.out.println("insuficiente");
        break;

        case 5:
        System.out.println("Regular");
        break;

        case 6:
        System.out.println("Regular");
        break;

        case 7:
        System.out.println("Bom");
        break;

        case 8:
        System.out.println("Bom");
        break;

        case 9:
        System.out.println("Excelente");
        break;

        case 10:
        System.out.println("Excelente");
        break;
        

}
 scanner.close();
}
}