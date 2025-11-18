public class Main {
    public static void main(String[] args) {
        System.out.println("=========================================");
        System.out.println("        TESTE DE LIVRO E REVISTA         ");
        System.out.println("=========================================");

        // 1. Criação de Objetos
        Livro livro1 = new Livro(
                "O Código Limpo",
                464,
                "Alta Books",
                2009
        );

        Revista revista1 = new Revista(
                "Scientific American (Edição 101)",
                80,
                "Duetto Editorial",
                2023
        );

        System.out.println("\n--- 1. Relatório Inicial ---");
        System.out.println("LIVRO:");
        System.out.println(livro1.relatorio());
        System.out.println("REVISTA:");
        System.out.println(revista1.relatorio());

        // 2. Testando Empréstimo Padrão (Livro)
        System.out.println("\n--- 2. Teste de Empréstimo Padrão (Livro) ---");
        System.out.println("Emprestando Livro (Padrão): " + livro1.emprestar());
        System.out.println("Status atual (Livro): " + livro1.consultarStatus());

        // Tentativa de emprestar novamente (Teste de Conferência Booleana)
        System.out.println("Tentando emprestar Livro de novo: " + livro1.emprestar());

        // 3. Testando Empréstimo com Sobrecarga (Dias Extras)
        System.out.println("\n--- 3. Teste de Sobrecarga (Revista) ---");
        // A Revista só tem o método emprestar() da superclasse, que usa o prazo de 7 dias.
        System.out.println("Emprestando Revista (Padrão): " + revista1.emprestar());
        System.out.println("Status atual (Revista): " + revista1.consultarStatus());

        // 4. Testando Empréstimo com Dias Extras (Livro)
        System.out.println("\n--- 4. Teste de Dias Extras (Livro) ---");

        // Primeiro devolvemos o livro para poder emprestar de novo
        System.out.println("Devolvendo Livro: " + livro1.devolver());

        // Novo empréstimo com 10 dias extras
        System.out.println("Emprestando Livro (10 dias extras): " + livro1.emprestar(10));
        System.out.println("Prazo base do Livro: " + livro1.calcularPrazoDevolucao() + " dias.");

        // 5. Testando Devolução
        System.out.println("\n--- 5. Teste de Devolução ---");
        System.out.println("Devolvendo Revista: " + revista1.devolver());
        System.out.println("Status atual (Revista): " + revista1.consultarStatus());

        // Tentativa de devolver item já disponível (Teste de Conferência Booleana)
        System.out.println("Tentando devolver Revista de novo: " + revista1.devolver());

        System.out.println("\n=========================================");
    }
}