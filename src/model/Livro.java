package model;

public abstract class Livro {
    private final int codigo;
    private final String titulo;
    private final String autor;
    private final int anoPublicacao;
    private final String isbn;
    private int quantidadeDisponivel;

    protected Livro(int codigo, String titulo, String autor, int anoPublicacao,
                    String isbn, int quantidadeDisponivel) {
        if (quantidadeDisponivel < 0) {
            throw new IllegalArgumentException("A quantidade disponível não pode ser negativa.");
        }
        this.codigo = codigo;
        this.titulo = titulo;
        this.autor = autor;
        this.anoPublicacao = anoPublicacao;
        this.isbn = isbn;
        this.quantidadeDisponivel = quantidadeDisponivel;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getQuantidadeDisponivel() {
        return quantidadeDisponivel;
    }

    public void retirarUnidade() {
        if (quantidadeDisponivel == 0) {
            throw new IllegalArgumentException("Livro sem unidades disponíveis.");
        }
        quantidadeDisponivel--;
    }

    public void reporUnidade() {
        quantidadeDisponivel++;
    }

    @Override
    public String toString() {
        return String.format("%d | %s | Autor: %s | Ano: %d | ISBN: %s | Disponíveis: %d",
                codigo, titulo, autor, anoPublicacao, isbn, quantidadeDisponivel);
    }

    @Override
    public final boolean equals(Object objeto) {
        if (!(objeto instanceof Livro)) {
            return false;
        }
        Livro outro = (Livro) objeto;
        return codigo == outro.codigo;
    }

    @Override
    public final int hashCode() {
        return Integer.hashCode(codigo);
    }
}
