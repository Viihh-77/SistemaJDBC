package org.example;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class LivroDAO {

    public void inserir (String titulo, String autor, int ano_publicacao) {
        String sql = "INSERT INTO livros (titulo, autor, ano_publicacao) VALUES (?,?,?)";

        try(Connection conn = Conexao.conectar();
            PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1,titulo);
            stmt.setString(2,autor);
            stmt.setInt(3,ano_publicacao);
            stmt.executeUpdate();

            System.out.println("Livro inserido com sucesso!");

        } catch (Exception erro) {
            erro.printStackTrace();
        }
    }

    public void atualizarAutor(String titulo, String novoAutor) {
        String sql = "UPDATE livros SET autor = ? WHERE titulo = ?";

        try (Connection conn = Conexao.conectar();
          PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, novoAutor);
            stmt.setString(2, titulo);
            stmt.executeUpdate();

            System.out.println("Autor atualizado com sucesso!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void deletarLivro(String titulo) {
        String sql = "DELETE FROM livros WHERE titulo = ?";

        try (Connection conn = Conexao.conectar();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, titulo);
            stmt.executeUpdate();

            System.out.print("Livro deletado com sucesso!");

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
