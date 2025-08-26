package org.example;

import java.sql.Connection;
import java.util.Scanner;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    static Scanner SC = new Scanner(System.in);

    public static void main(String[] args) {

        int escolha;

        do {

            System.out.println(" ");
            System.out.println("|---------------------------|");
            System.out.println("| 1 - Cadastro usuario       |");
            System.out.println("| 2 - Cadastro aluno         |");
            System.out.println("| 3 - Cadastro produtos      |");
            System.out.println("| 4 - Cadastro pedidos       |");
            System.out.println("| 5 - Cadastro livros        |");
            System.out.println("| 6 - Cadastro funcionarios  |");
            System.out.println("| 7 - Atualizar              |");
            System.out.println("| 8 - Deletar                |");
            System.out.println("|                            |");
            System.out.println("| 0 - Sair                   |");
            System.out.println("|----------------------------|");
            System.out.println(" ");
            escolha = SC.nextInt();
            SC.nextLine();

            switch (escolha) {

                case 1 -> {
                    System.out.println("Nome: ");
                    String nome = SC.nextLine();

                    System.out.println("Email ");
                    String email = SC.nextLine();

                    UsuarioDAO dao = new UsuarioDAO();

                    dao.inserir(nome, email);
                }

                case 2 -> {
                    System.out.println("Nome: ");
                    String nome = SC.nextLine();

                    System.out.println("Matricula: ");
                    String matricula = SC.nextLine();

                    System.out.println("Curso: ");
                    String curso = SC.nextLine();

                    AlunoDAO dao = new AlunoDAO();

                    dao.inserir(nome, matricula, curso);
                }

                case 3 -> {
                    System.out.println("Nome: ");
                    String nome = SC.nextLine();

                    System.out.println("Preço: ");
                    double preco = SC.nextDouble();

                    System.out.println("Quantidade: ");
                    int quantidade = SC.nextInt();

                    ProdutoDAO dao = new ProdutoDAO();

                    dao.inserir(nome, preco, quantidade);
                }

                case 4 -> {
                    System.out.println("Cliente: ");
                    String nome = SC.nextLine();

                    System.out.println("total: ");
                    double total = SC.nextDouble();

                    PedidoDAO dao = new PedidoDAO();

                    dao.inserir(nome, total);
                }

                case 5 -> {
                    System.out.println("Titulo: ");
                    String titulo = SC.nextLine();

                    System.out.println("Autor: ");
                    String autor = SC.nextLine();

                    System.out.println("Ano de publicação: ");
                    int anoPubli = SC.nextInt();

                    LivroDAO dao = new LivroDAO();

                    dao.inserir(titulo, autor, anoPubli);
                }

                case 6 -> {
                    System.out.println("Nome: ");
                    String nome = SC.nextLine();

                    System.out.println("Cargo: ");
                    String cargo = SC.nextLine();

                    System.out.println("Salario: ");
                    double salario = SC.nextDouble();

                    FuncionarioDAO dao = new FuncionarioDAO();

                    dao.inserir(nome, cargo, salario);
                }

                case 7 -> {

                    System.out.println(" ");
                    System.out.println("|------------------------------------------|");
                    System.out.println("| 1 - Atualizar Email do Usuário           |");
                    System.out.println("| 2 - Atualizar Curso do Aluno             |");
                    System.out.println("| 3 - Atualizar Preço do Produto           |");
                    System.out.println("| 4 - Atualizar Valor do Pedido            |");
                    System.out.println("| 5 - Atualizar Autor do Livro             |");
                    System.out.println("| 6 - Atualizar Salário do Funcionário     |");
                    System.out.println("|------------------------------------------|");
                    System.out.println(" ");
                    int escolhaAtualizar;
                    escolhaAtualizar = SC.nextInt();
                    SC.nextLine();

                    switch (escolhaAtualizar) {

                        case 1 -> {
                            System.out.println("Nome: ");
                            String nome = SC.nextLine();

                            System.out.println("Novo email: ");
                            String novoEmail = SC.nextLine();

                            UsuarioDAO dao = new UsuarioDAO();
                            dao.atualizarEmail(nome,novoEmail);
                        }

                        case 2 -> {
                            System.out.println("Nome: ");
                            String nome = SC.nextLine();

                            System.out.println("matricula: ");
                            String matricula = SC.nextLine();

                            System.out.println("Novo curso: ");
                            String novoCurso = SC.nextLine();

                            AlunoDAO dao = new AlunoDAO();
                            dao.atualizarCurso(nome,matricula,novoCurso);
                        }

                        case 3 -> {
                            System.out.println("Nome: ");
                            String nome = SC.nextLine();

                            System.out.println("Novo preço: ");
                            double novoPreco = SC.nextDouble();

                            System.out.println("Quantidade: ");
                            int quantidade = SC.nextInt();

                            ProdutoDAO dao = new ProdutoDAO();
                            dao.atualizarPreco(nome,novoPreco,quantidade);
                        }

                        case 4 -> {
                            System.out.println("ID: ");
                            int id = SC.nextInt();

                            System.out.println("Novo total: ");
                            double novoTotal= SC.nextDouble();

                            PedidoDAO dao = new PedidoDAO();
                            dao.atualizarValor(id, novoTotal);
                        }

                        case 5 -> {
                            System.out.println("Titulo: ");
                            String titulo = SC.nextLine();

                            System.out.println("Novo autor: ");
                            String novoAutor = SC.nextLine();

                            LivroDAO dao = new LivroDAO();
                            dao.atualizarAutor(titulo,novoAutor);
                        }

                        case 6 -> {
                            System.out.println("Nome: ");
                            String nome = SC.nextLine();

                            System.out.println("Novo salario: ");
                            double novoSalario = SC.nextDouble();

                            FuncionarioDAO dao = new FuncionarioDAO();
                            dao.atualizarSalario(nome,novoSalario);
                        }
                    }
                }

                case 8 -> {

                    System.out.println(" ");
                    System.out.println("|---------------------------|");
                    System.out.println("| 1 - Deletar Usuario       |");
                    System.out.println("| 2 - Deletar Aluno         |");
                    System.out.println("| 3 - Deletar Produto       |");
                    System.out.println("| 4 - Deletar Pedido        |");
                    System.out.println("| 5 - Deletar Livro         |");
                    System.out.println("| 6 - Deletar Funcionario   |");
                    System.out.println("|---------------------------|");
                    System.out.println(" ");
                    int escolhaDeletar;
                    escolhaDeletar = SC.nextInt();
                    SC.nextLine();

                    switch (escolhaDeletar) {

                        case 1 -> {
                            System.out.println("Nome: ");
                            String nome = SC.nextLine();

                            UsuarioDAO dao = new UsuarioDAO();
                            dao.deletarUsuario(nome);
                        }

                        case 2 -> {
                            System.out.println("Matricula: ");
                            String matricula = SC.nextLine();

                            AlunoDAO dao = new AlunoDAO();
                            dao.deletarAluno(matricula);
                        }

                        case 3 -> {
                            System.out.println("Nome: ");
                            String nome = SC.nextLine();

                            ProdutoDAO dao = new ProdutoDAO();
                            dao.deletarProduto(nome);
                        }

                        case 4 -> {
                            System.out.println("ID: ");
                            int id = SC.nextInt();

                            PedidoDAO dao = new PedidoDAO();
                            dao.deletarPedido(id);
                        }

                        case 5 -> {
                            System.out.println("Titulo: ");
                            String titulo = SC.nextLine();

                            LivroDAO dao = new LivroDAO();
                            dao.deletarLivro(titulo);
                        }

                        case 6 -> {
                            System.out.println("Nome: ");
                            String nome = SC.nextLine();

                            FuncionarioDAO dao = new FuncionarioDAO();
                            dao.deletarFuncionario(nome);
                        }
                    }
                }
            }

        } while (escolha != 0);
            System.out.println("Sistema finalizado!");
    }
}