public class While02 {
    public static void main(String[] args) {
        // lendo warray com While
         String [] tarefas = {
            "Fazer rapel",
            "Jogar no PC",
            "Fazer rapel",
            "Comer"
        };

        int c = 0;

        while (c < tarefas.length) {
            System.out.println("Elemento na posicao " + c + ": " + tarefas[c]);
            c++;
        }
}

}