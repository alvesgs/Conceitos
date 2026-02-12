public class EstruturaCondicional {
    public static void main(String[] args) {
        int numero = 0;
        int numero2 = -1;

        // estrutura simples

        if (numero > 0) {
            System.out.println("E positivo!");
        }

        // estrtura composta

        if(numero2 > 0){
            System.out.println("E positivo!");
        } else{
            System.out.println("E negativo");
        }

        // estrutura alinhada

        if (numero > 0){
            System.out.println("E positivo!");
        } else if (numero < 0){
            System.out.println("E negativo");
        } else{
            System.out.println("E nulo");
        }
    }
}
