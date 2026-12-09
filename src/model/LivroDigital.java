package model;

public class LivroDigital extends Livro {
    public LivroDigital(int codigo, String titulo, String autor, int anoPublicacao,
                      String isbn, int quantidadeDisponivel) {
        super(codigo, titulo, autor, anoPublicacao, isbn, quantidadeDisponivel);
    }

    @Override
    public String toString() {
        return "[Digital] " + super.toString();
    }
}
