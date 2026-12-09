package model;

public class Emprestimo {
    private final int codigo;
    private final Livro livro;
    private final Usuario usuario;
    private boolean ativo = true;

    public Emprestimo(int codigo, Livro livro, Usuario usuario) {
        this.codigo = codigo;
        this.livro = livro;
        this.usuario = usuario;
        livro.retirarUnidade();
    }

    public int getCodigo() {
        return codigo;
    }

    public int getCodigoUsuario() {
        return usuario.getCodigo();
    }

    public boolean isAtivo() {
        return ativo;
    }

    public void devolver() {
        if (!ativo) {
            throw new IllegalArgumentException("Este empréstimo já foi devolvido.");
        }
        livro.reporUnidade();
        ativo = false;
    }

    @Override
    public String toString() {
        return String.format("Empréstimo %d | Usuário %d | Livro %d - %s | %s",
                codigo, usuario.getCodigo(), livro.getCodigo(), livro.getTitulo(),
                ativo ? "Ativo" : "Devolvido");
    }
}
