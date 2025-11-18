public class Livro extends ItemBase{
    public Livro(String titulo,int numeroPaginas, String editora, int anoPublicacao) {
        super(titulo, numeroPaginas, editora, anoPublicacao);
    }

    @Override
    public String emprestar() {
        return super.emprestar() + " Prazo padrão: 15 dias.";
    }

    @Override
    public int calcularPrazoDevolucao() {
        return 15;
    }

    public String emprestar(int diasExtras) {
        if (this.emprestado)
            return "Livro já está emprestado!";

        this.emprestado = true;
        return "Livro emprestado com sucesso! Prazo total: " + (calcularPrazoDevolucao() + diasExtras) + " dias.";
    }
}
