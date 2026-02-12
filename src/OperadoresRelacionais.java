public class OperadoresRelacionais {
    public static void main(String[] args) {
        int a = 10;
        int b = 5;

        boolean igual = (a == b);
        System.out.println("Igualdade: " + igual);

        boolean diferente = (a != b);
        System.out.println("Diferenca: " + diferente);

        boolean maior = (a > b);
        System.out.println("maior: " + maior);

        boolean maiorigual = (a >= b);
        System.out.println("maior ou igual: " + maiorigual);

        boolean menor = (a <= b);
        System.out.println("maior ou igual: " + menor);
    }
}
