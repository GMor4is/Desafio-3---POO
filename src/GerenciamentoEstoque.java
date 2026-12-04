import java.sql.SQLException;
import java.sql.Connection;

import util.ConexaoBanco;

public class GerenciamentoEstoque {

    public static void main(String[] args) {
        try {
            Connection conexao = ConexaoBanco.getConexao();
            System.out.println("Conexão com o banco de dados estabelecida com sucesso!");
            conexao.close();

        } catch (SQLException e) {
            e.printStackTrace();
            System.out.println("Falha ao conectar ao banco de dados: " + e.getMessage());
        }
    }

}