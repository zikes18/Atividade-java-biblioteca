public abstract class ItemBase implements IRegraComum{
    private String titulo;
    private int numeroPaginas;
    private String editora;
    private int anoPublicacao;
    boolean emprestado;

    public ItemBase(String titulo, int numeroPaginas, String editora, int anoPublicacao) {
        this.titulo = titulo;
        this.numeroPaginas = numeroPaginas;
        this.editora = editora;
        this.anoPublicacao = anoPublicacao;
        this.emprestado = false;
    }

    public abstract int calcularPrazoDevolucao();

    public String relatorio(){
        return """
                    Título: %s
                    Páginas: %d
                    Editora: %s
                    Ano: %d
                    Situação: %s
                """.formatted(
                titulo,
                numeroPaginas,
                editora,
                anoPublicacao,
                emprestado ? "Emprestado" : "Disponível");
    }

    @Override
    public String emprestar() {
        if (emprestado)
            return "Item já está emprestado!";
        emprestado = true;
        return "Empréstimo realizado com sucesso!";
    }

    @Override
    public String devolver() {
        if (!emprestado)
            return "Item não está emprestado!";
        emprestado = false;
        return "Item devolvido com sucesso!";
    }

    @Override
    public String consultarStatus() {
        return emprestado ? "Emprestado" : "Disponível";
    }
}
