package school.sptech;

import java.io.FileInputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

public class ConexaoSQL {

    public static Connection conectar() {

        Properties props = new Properties();

        try (FileInputStream arquivo = new FileInputStream("config.properties")) {
            props.load(arquivo);
        } catch (IOException erro) {
            System.out.println("Nao foi possivel ler o config.properties!");
            erro.printStackTrace();
            return null;
        }

        try {
            Connection conexao = DriverManager.getConnection(
                    props.getProperty("db.url"),
                    props.getProperty("db.usuario"),
                    props.getProperty("db.senha")
            );

            System.out.println("Conexão realizada com sucesso!");
            return conexao;

        } catch (SQLException erro) {
            System.out.println("Erro ao conectar com o banco!");
            erro.printStackTrace();
            return null;
        }
    }
}