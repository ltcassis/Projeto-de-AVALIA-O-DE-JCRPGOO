package service;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Locale;

import model.Emprestimo;
import model.Livro;
import model.Usuario;

public class Biblioteca {
    private final RepositorioGenerico<Livro> livros = new RepositorioGenerico<>();
    private final RepositorioGenerico<Usuario> usuarios = new RepositorioGenerico<>();
    private final RepositorioGenerico<Emprestimo> emprestimos = new RepositorioGenerico<>();

    public void cadastrarLivro(Livro livro) {
        if (!livros.cadastrar(livro.getCodigo(), livro)) {
            throw new IllegalArgumentException("Já existe um livro com esse código.");
        }
    }

    public void cadastrarUsuario(Usuario usuario) {
        if (!usuarios.cadastrar(usuario.getCodigo(), usuario)) {
            throw new IllegalArgumentException("Já existe um usuário com esse código.");
        }
    }

    public Livro consultarLivro(int codigo) {
        Livro livro = livros.buscar(codigo);
        if (livro == null) {
            throw new IllegalArgumentException("Livro não cadastrado.");
        }
        return livro;
    }

    public List<Livro> consultarTitulo(String trecho) {
        List<Livro> encontrados = new ArrayList<>();
        String busca = trecho.toLowerCase(Locale.ROOT);
        for (Livro livro : livros.listar()) {
            if (livro.getTitulo().toLowerCase(Locale.ROOT).contains(busca)) {
                encontrados.add(livro);
            }
        }
        return encontrados;
    }

    public Collection<Livro> listarLivros() {
        return livros.listar();
    }

    public Collection<Usuario> listarUsuarios() {
        return usuarios.listar();
    }

    public Emprestimo emprestar(int codigoUsuario, int codigoLivro) {
        Usuario usuario = consultarUsuario(codigoUsuario);
        Livro livro = consultarLivro(codigoLivro);
        int codigo = emprestimos.quantidade() + 1;
        Emprestimo emprestimo = new Emprestimo(codigo, livro, usuario);
        emprestimos.cadastrar(codigo, emprestimo);
        return emprestimo;
    }

    public void devolver(int codigo) {
        Emprestimo emprestimo = emprestimos.buscar(codigo);
        if (emprestimo == null) {
            throw new IllegalArgumentException("Empréstimo inexistente.");
        }
        emprestimo.devolver();
    }

    public List<Emprestimo> listarEmprestimosAtivos() {
        List<Emprestimo> ativos = new ArrayList<>();
        for (Emprestimo emprestimo : emprestimos.listar()) {
            if (emprestimo.isAtivo()) {
                ativos.add(emprestimo);
            }
        }
        return ativos;
    }

    public List<Emprestimo> consultarEmprestimosUsuario(int codigoUsuario) {
        consultarUsuario(codigoUsuario);
        List<Emprestimo> historico = new ArrayList<>();
        for (Emprestimo emprestimo : emprestimos.listar()) {
            if (emprestimo.getCodigoUsuario() == codigoUsuario) {
                historico.add(emprestimo);
            }
        }
        return historico;
    }

    public long contarUnidadesDisponiveis() {
        long total = 0;
        for (Livro livro : livros.listar()) {
            total += livro.getQuantidadeDisponivel();
        }
        return total;
    }

    private Usuario consultarUsuario(int codigo) {
        Usuario usuario = usuarios.buscar(codigo);
        if (usuario == null) {
            throw new IllegalArgumentException("Usuário não cadastrado.");
        }
        return usuario;
    }
}
