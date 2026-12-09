# Sistema de Gerenciamento de Biblioteca

**Instituição** — IFSP Campus Jacareí  
**Disciplina** — JCRPGOO  
**Atividade** — Aula 18, Características Adicionais do Java  
**Identificação** — Letícia de Assis e Silva Leite

## Descrição

Aplicação de console em Java para cadastrar livros físicos e digitais, cadastrar usuários e registrar empréstimos e devoluções. O acervo pode ser consultado por código ou por trecho do título. O relatório reúne as listagens e os totais da sessão.

Os dados são mantidos em memória durante a execução. O relatório conta os livros cadastrados por código e as unidades disponíveis pela soma das quantidades de cada livro.

## Compilação e execução

Instale um JDK e abra o terminal na pasta que contém este README. O projeto foi verificado com o JDK 21 e usa apenas a biblioteca padrão do Java.

```sh
mkdir classes
javac -encoding UTF-8 -d classes src/app/Main.java src/model/*.java src/service/*.java
java -cp classes app.Main
```

No PowerShell, se o terminal não expandir os curingas, execute a compilação desta forma.

```powershell
javac -encoding UTF-8 -d classes (Get-ChildItem src -Recurse -Filter *.java).FullName
```

## Funcionalidades

| Opções | Operação |
| --- | --- |
| 1 e 2 | Cadastrar livros e usuários. Cada cadastro rejeita códigos já utilizados na respectiva coleção. |
| 3 e 4 | Consultar livro por código ou por trecho do título, sem distinção de maiúsculas e minúsculas, e listar o acervo com as quantidades disponíveis. |
| 5 e 6 | Emprestar uma unidade a um usuário cadastrado e devolver pelo código do empréstimo. A devolução repõe uma unidade e encerra o registro, que fica no histórico. |
| 7 e 8 | Listar os empréstimos ativos e consultar o histórico de um usuário, com o título do livro e a situação de cada empréstimo. |
| 9 | Exibir os livros, os usuários, os empréstimos ativos e os três totais solicitados. |
| 0 | Encerrar a aplicação. |

## Recursos Java utilizados

| Requisito | Aplicação no código |
| --- | --- |
| RI01 — Entrada e saída | `app.Main` lê os campos com `Scanner` e usa `System.out.print()` e `System.out.println()` para os prompts e resultados. |
| RI02 e RI03 — Wrapper, autoboxing e unboxing | O repositório usa chaves `Integer`. Ao inserir ou buscar um código do tipo `int`, Java faz autoboxing. Na leitura do menu e dos códigos, `Integer.valueOf()` converte o texto em `Integer`, que sofre unboxing ao ser comparado com o mínimo e retornado como `int`. |
| RI04 — For-each | A aplicação percorre as coleções para exibir registros, buscar títulos, filtrar empréstimos e somar as unidades disponíveis. |
| RI05 a RI08 — Herança, `this`, `super` e sobrescrita | `LivroFisico` e `LivroDigital` estendem `Livro`. Os construtores usam `super()`, e `this` distingue os atributos dos parâmetros. Cada subclasse sobrescreve `toString()` com `@Override` e reaproveita `super.toString()`. A listagem chama a versão da classe concreta, embora o acervo seja uma coleção de `Livro`. |
| RI09 — Métodos de `Object` | `Livro` sobrescreve `toString()`, `equals()` e `hashCode()`. Dois livros são iguais quando têm o mesmo código, e o cálculo do hash usa esse mesmo critério. |
| RI10 e RI11 — Generics e coleções | `RepositorioGenerico<T>` reaproveita as operações de cadastro, consulta e listagem para livros, usuários e empréstimos. Usa `LinkedHashMap<Integer, T>` para consultar por código e preservar a ordem dos cadastros. As consultas filtradas retornam listas tipadas com `ArrayList`. |
| RI12 — Pacotes | `model` reúne as classes de domínio, `service` implementa as operações e o armazenamento, e `app` contém a interface de console. |

## Demonstração

Use os dados fictícios abaixo para reproduzir o teste em uma sessão nova.

| Cadastro | Dados na ordem solicitada |
| --- | --- |
| Livro físico | Tipo 1, código 101, Estruturas de Dados, Ana Campos, 2022, ISBN 9780000000033, quantidade 1 |
| Livro digital | Tipo 2, código 102, Banco de Dados, João Lima, 2024, ISBN 9780000000040, quantidade 2 |
| Usuário | Código 201, Marina Silva, CPF 000.000.000-00, marina@example.com |

1. Consulte o livro 101 pelo código e faça uma busca por título usando o trecho `DADOS`. A segunda consulta mostra os dois livros. Use a opção 4 para listar o acervo.
2. Registre o empréstimo do livro 101 para o usuário 201. Confira o registro ativo na opção 7 e os totais na opção 9.
3. Tente emprestar o livro 101 novamente. A aplicação informa que o livro está sem unidades disponíveis.
4. Devolva pelo código do empréstimo exibido no registro. Consulte o histórico do usuário 201 e abra o relatório novamente. Use a opção 0 para encerrar.

Trechos da execução, na ordem das operações de empréstimo e devolução.

```text
Empréstimo registrado. Código: 1
Empréstimo 1 | Usuário 201 | Livro 101 - Estruturas de Dados | Ativo
Total de livros cadastrados (títulos por código): 2
Total de livros disponíveis (unidades): 2
Total de empréstimos ativos: 1
Livro sem unidades disponíveis.
Devolução registrada.
Empréstimo 1 | Usuário 201 | Livro 101 - Estruturas de Dados | Devolvido
Total de livros disponíveis (unidades): 3
Total de empréstimos ativos: 0
```
