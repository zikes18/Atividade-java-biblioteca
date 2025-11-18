public class Revista extends ItemBase{
    public Revista(String titulo,int numeroPaginas, String editora, int anoPublicacao) {
        super(titulo, numeroPaginas, editora, anoPublicacao);
    }


    @Override
    public int calcularPrazoDevolucao() {
        return 7;
    }

    @Override
    public String emprestar() {
        return super.emprestar() + " Prazo padrão: 7 dias.";
    }
}
