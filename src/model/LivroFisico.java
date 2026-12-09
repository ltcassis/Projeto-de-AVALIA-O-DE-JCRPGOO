package model;

public class LivroFisico extends Livro {
    public LivroFisico(int codigo, String titulo, String autor, int anoPublicacao,
                      String isbn, int quantidadeDisponivel) {
        super(codigo, titulo, autor, anoPublicacao, isbn, quantidadeDisponivel);
    }

    @Override
    public String toString() {
        return "[Físico] " + super.toString();
    }
}
