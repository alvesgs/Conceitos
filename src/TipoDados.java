public class TipoDados {
    public static void main(String[] args) {
        // tipo primitivo
        byte numero = 8;   // armazena ate 8 bytes
        int idade = 25;    // armazena dados inteiros
        double altura = 1.83; // armazena numeros do tipo ponto flutuante com maior precisao
        float peso = 75.5f; // armazena numeros do tipo fulutante com precisao mais simples
        boolean ativo = true; // true or false
        char inicial = 'V'; // armazena so um valor


        // classes wrapper
        Byte numeroWrapper = numero; // tipo byte
        Integer idadeWrapper = idade; // tipo inteiro
        Double alturaWrapper = altura; // tipo ponto flutuante
        Float pesoWrapper = peso; //tipo ponto flutuante simples
        Boolean ativoWrapper = ativo; // tipo true or false

        String nome = "Vitor"; // tipo String

        System.out.println(numero);
        System.out.println(idade);
        System.out.println(altura);
        System.out.println(peso);
        System.out.println(ativo);
        System.out.println(inicial);
        
    }
}
