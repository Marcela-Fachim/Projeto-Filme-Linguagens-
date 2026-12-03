package school.sptech;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

public class FilmeDAO {

    // Salva o filme e tudo que depende dele (genero, diretor, atores e tipo)
    // em uma unica transacao: ou grava tudo, ou nao grava nada.
    public static boolean salvar(Filme filme) {

        try (Connection conexao = ConexaoSQL.conectar()) {

            if (conexao == null) {
                return false;
            }

            conexao.setAutoCommit(false);

            try {
                int idGenero = buscarOuInserirGenero(conexao, filme.getGenero());
                int idDiretor = buscarOuInserirDiretor(conexao, filme.getDiretor());
                int idFilme = inserirFilme(conexao, filme, idGenero, idDiretor);

                inserirTipo(conexao, filme, idFilme);

                for (Ator ator : filme.getAtores()) {
                    int idAtor = buscarOuInserirAtor(conexao, ator);
                    vincularAtor(conexao, idFilme, idAtor);
                }

                conexao.commit();
                return true;

            } catch (SQLException erro) {
                conexao.rollback();
                throw erro;
            }

        } catch (SQLException erro) {
            System.out.println("Erro ao salvar o filme no banco!");
            erro.printStackTrace();
            return false;
        }
    }

    private static int buscarOuInserirGenero(Connection con, Genero genero)
            throws SQLException {

        String select = "SELECT id_genero FROM genero WHERE nome = ?";
        try (PreparedStatement stmt = con.prepareStatement(select)) {
            stmt.setString(1, genero.getNome());
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        String insert = "INSERT INTO genero (nome, descricao) VALUES (?, ?)";
        try (PreparedStatement stmt = con.prepareStatement(
                insert, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, genero.getNome());
            stmt.setString(2, genero.getDescricao());
            stmt.executeUpdate();
            return idGerado(stmt);
        }
    }

    private static int buscarOuInserirDiretor(Connection con, Diretor diretor)
            throws SQLException {

        String select = "SELECT id_diretor FROM diretor WHERE nome = ? AND nacionalidade = ?";
        try (PreparedStatement stmt = con.prepareStatement(select)) {
            stmt.setString(1, diretor.getNome());
            stmt.setString(2, diretor.getNacionalidade());
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        String insert = "INSERT INTO diretor (nome, nacionalidade) VALUES (?, ?)";
        try (PreparedStatement stmt = con.prepareStatement(
                insert, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, diretor.getNome());
            stmt.setString(2, diretor.getNacionalidade());
            stmt.executeUpdate();
            return idGerado(stmt);
        }
    }

    private static int buscarOuInserirAtor(Connection con, Ator ator)
            throws SQLException {

        String select = "SELECT id_ator FROM ator WHERE nome = ? AND nacionalidade = ?";
        try (PreparedStatement stmt = con.prepareStatement(select)) {
            stmt.setString(1, ator.getNome());
            stmt.setString(2, ator.getNacionalidade());
            try (ResultSet rs = stmt.executeQuery()) {
                if (rs.next()) {
                    return rs.getInt(1);
                }
            }
        }

        String insert = "INSERT INTO ator (nome, nacionalidade) VALUES (?, ?)";
        try (PreparedStatement stmt = con.prepareStatement(
                insert, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, ator.getNome());
            stmt.setString(2, ator.getNacionalidade());
            stmt.executeUpdate();
            return idGerado(stmt);
        }
    }

    private static int inserirFilme(Connection con, Filme filme,
                                    int idGenero, int idDiretor)
            throws SQLException {

        String sql = "INSERT INTO filme "
                + "(titulo, ano, duracao, sinopse, nota, fk_genero, fk_diretor) "
                + "VALUES (?, ?, ?, ?, ?, ?, ?)";

        try (PreparedStatement stmt = con.prepareStatement(
                sql, Statement.RETURN_GENERATED_KEYS)) {
            stmt.setString(1, filme.getTitulo());
            stmt.setInt(2, filme.getAno());
            stmt.setInt(3, filme.getDuracao());
            stmt.setString(4, filme.getSinopse());
            stmt.setDouble(5, filme.getNota());
            stmt.setInt(6, idGenero);
            stmt.setInt(7, idDiretor);
            stmt.executeUpdate();
            return idGerado(stmt);
        }
    }

    // Grava na tabela do tipo certo (nacional, internacional ou documentario)
    private static void inserirTipo(Connection con, Filme filme, int idFilme)
            throws SQLException {

        String sql;
        String valor;

        if (filme instanceof FilmeNacional) {
            sql = "INSERT INTO filme_nacional (id_filme, idioma) VALUES (?, ?)";
            valor = ((FilmeNacional) filme).getIdioma();
        } else if (filme instanceof FilmeInternacional) {
            sql = "INSERT INTO filme_internacional (id_filme, idioma_original) VALUES (?, ?)";
            valor = ((FilmeInternacional) filme).getIdiomaOriginal();
        } else if (filme instanceof Documentario) {
            sql = "INSERT INTO documentario (id_filme, tema) VALUES (?, ?)";
            valor = ((Documentario) filme).getTema();
        } else {
            return;
        }

        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, idFilme);
            stmt.setString(2, valor);
            stmt.executeUpdate();
        }
    }

    private static void vincularAtor(Connection con, int idFilme, int idAtor)
            throws SQLException {

        // IGNORE evita erro se o mesmo ator for digitado duas vezes no mesmo filme
        String sql = "INSERT IGNORE INTO filme_ator (fk_filme, fk_ator) VALUES (?, ?)";

        try (PreparedStatement stmt = con.prepareStatement(sql)) {
            stmt.setInt(1, idFilme);
            stmt.setInt(2, idAtor);
            stmt.executeUpdate();
        }
    }

    private static int idGerado(Statement stmt) throws SQLException {
        try (ResultSet chaves = stmt.getGeneratedKeys()) {
            chaves.next();
            return chaves.getInt(1);
        }
    }
}
