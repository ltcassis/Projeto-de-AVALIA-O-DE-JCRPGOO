package app;

import java.util.Collection;
import java.util.NoSuchElementException;
import java.util.Scanner;

import model.Emprestimo;
import model.Livro;
import model.LivroDigital;
import model.LivroFisico;
import model.Usuario;
import service.Biblioteca;

public class Main {
    private final Scanner entrada;
    private final Biblioteca biblioteca = new Biblioteca();

    private Main(Scanner entrada) {
        this.entrada = entrada;
    }

    public static void main(String[] args) {
        try (Scanner entrada = new Scanner(System.in)) {
            new Main(entrada).executar();
        }
    }

    private void executar() {
        while (true) {
            System.out.println("\n========== SISTEMA DE BIBLIOTECA =========="
                    + "\n1. Cadastrar livro\n2. Cadastrar usuário\n3. Consultar livro"
                    + "\n4. Listar livros\n5. Realizar empréstimo\n6. Realizar devolução"
                    + "\n7. Listar empréstimos ativos\n8. Consultar empréstimos por usuário"
                    + "\n9. Relatórios\n0. Sair");
            try {
                int opcao = lerInteiro("Escolha uma opção: ", 0);
                switch (opcao) {
                    case 1:
                        cadastrarLivro();
                        break;
                    case 2:
                        cadastrarUsuario();
                        break;
                    case 3:
                        consultarLivro();
                        break;
                    case 4:
                        exibirLista(biblioteca.listarLivros(), "Nenhum livro cadastrado.");
                        break;
                    case 5:
                        realizarEmprestimo();
                        break;
                    case 6:
                        biblioteca.devolver(lerInteiro("Código do empréstimo: ", 1));
                        System.out.println("Devolução registrada.");
                        break;
                    case 7:
                        exibirLista(biblioteca.listarEmprestimosAtivos(), "Nenhum empréstimo ativo.");
                        break;
                    case 8:
                        int usuario = lerInteiro("Código do usuário: ", 1);
                        exibirLista(biblioteca.consultarEmprestimosUsuario(usuario),
                                "Nenhum empréstimo para este usuário.");
                        break;
                    case 9:
                        exibirRelatorio();
                        break;
                    case 0:
                        System.out.println("Sistema encerrado.");
                        return;
                    default:
                        System.out.println("Opção inválida.");
                }
            } catch (IllegalArgumentException erro) {
                System.out.println(erro.getMessage());
            } catch (NoSuchElementException fimDaEntrada) {
                System.out.println("\nSistema encerrado.");
                return;
            }
        }
    }

    private void cadastrarLivro() {
        int tipo = lerInteiro("Tipo (1. Físico, 2. Digital): ", 1);
        if (tipo != 1 && tipo != 2) {
            throw new IllegalArgumentException("Tipo de livro inválido.");
        }
        int codigo = lerInteiro("Código: ", 1);
        String titulo = lerTexto("Título: ");
        String autor = lerTexto("Autor: ");
        int ano = lerInteiro("Ano de publicação: ", 1);
        String isbn = lerTexto("ISBN: ");
        int quantidade = lerInteiro("Quantidade disponível: ", 0);

        Livro livro = tipo == 1
                ? new LivroFisico(codigo, titulo, autor, ano, isbn, quantidade)
                : new LivroDigital(codigo, titulo, autor, ano, isbn, quantidade);
        biblioteca.cadastrarLivro(livro);
        System.out.println("Livro cadastrado.");
    }

    private void cadastrarUsuario() {
        int codigo = lerInteiro("Código: ", 1);
        String nome = lerTexto("Nome: ");
        String cpf = lerTexto("CPF: ");
        String email = lerTexto("E-mail: ");
        biblioteca.cadastrarUsuario(new Usuario(codigo, nome, cpf, email));
        System.out.println("Usuário cadastrado.");
    }

    private void consultarLivro() {
        int modo = lerInteiro("Consultar por (1. Código, 2. Título): ", 1);
        if (modo == 1) {
            System.out.println(biblioteca.consultarLivro(lerInteiro("Código do livro: ", 1)));
        } else if (modo == 2) {
            exibirLista(biblioteca.consultarTitulo(lerTexto("Título ou trecho: ")),
                    "Nenhum livro com esse título.");
        } else {
            System.out.println("Opção de consulta inválida.");
        }
    }

    private void realizarEmprestimo() {
        int usuario = lerInteiro("Código do usuário: ", 1);
        int livro = lerInteiro("Código do livro: ", 1);
        Emprestimo emprestimo = biblioteca.emprestar(usuario, livro);
        System.out.println("Empréstimo registrado. Código: " + emprestimo.getCodigo());
    }

    private void exibirRelatorio() {
        Collection<Livro> livros = biblioteca.listarLivros();
        Collection<Emprestimo> ativos = biblioteca.listarEmprestimosAtivos();

        System.out.println("\nLivros cadastrados");
        exibirLista(livros, "Nenhum livro cadastrado.");
        System.out.println("\nUsuários cadastrados");
        exibirLista(biblioteca.listarUsuarios(), "Nenhum usuário cadastrado.");
        System.out.println("\nEmpréstimos ativos");
        exibirLista(ativos, "Nenhum empréstimo ativo.");
        System.out.println("\nTotal de livros cadastrados (títulos por código): " + livros.size());
        System.out.println("Total de livros disponíveis (unidades): "
                + biblioteca.contarUnidadesDisponiveis());
        System.out.println("Total de empréstimos ativos: " + ativos.size());
    }

    private void exibirLista(Collection<?> registros, String mensagemVazia) {
        if (registros.isEmpty()) {
            System.out.println(mensagemVazia);
        }
        for (Object registro : registros) {
            System.out.println(registro);
        }
    }

    private int lerInteiro(String campo, int minimo) {
        System.out.print(campo);
        Integer valor;
        try {
            valor = Integer.valueOf(entrada.nextLine().trim());
        } catch (NumberFormatException erro) {
            throw new IllegalArgumentException("Informe um número inteiro.");
        }
        if (valor < minimo) {
            throw new IllegalArgumentException("Informe um inteiro maior ou igual a " + minimo + ".");
        }
        return valor;
    }

    private String lerTexto(String campo) {
        System.out.print(campo);
        String texto = entrada.nextLine().trim();
        if (texto.isEmpty()) {
            throw new IllegalArgumentException("O campo não pode ficar em branco.");
        }
        return texto;
    }
}
