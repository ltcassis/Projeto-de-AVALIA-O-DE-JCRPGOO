package model;

public class Usuario {
    private final int codigo;
    private final String nome;
    private final String cpf;
    private final String email;

    public Usuario(int codigo, String nome, String cpf, String email) {
        this.codigo = codigo;
        this.nome = nome;
        this.cpf = cpf;
        this.email = email;
    }

    public int getCodigo() {
        return codigo;
    }

    @Override
    public String toString() {
        return String.format("%d | %s | CPF: %s | E-mail: %s", codigo, nome, cpf, email);
    }
}
