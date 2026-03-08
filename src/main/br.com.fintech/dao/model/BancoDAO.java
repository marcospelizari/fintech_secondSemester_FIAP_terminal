package dao.model;

import connection.ConnectionFactory;
import dao.interfaces.IBancoDAO;
import model.Banco;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class BancoDAO implements IBancoDAO {

    @Override
    public List<Banco> listar() throws SQLException {
        try (Connection conexao = ConnectionFactory.getConnection();
        PreparedStatement stm = conexao.prepareStatement("SELECT * FROM L_BANCO");) {
            ResultSet result = stm.executeQuery();
            List<Banco> lista = new ArrayList<>();
            while (result.next()) {
                lista.add(parseBanco(result));
            }
            return lista;
        }
    }

    @Override
    public Long buscarIdBancoPorCodigo(int cdBanco) throws SQLException {
        if (cdBanco == 0) {
            throw new IllegalArgumentException("Código invalido");
        }
        try (Connection conexao = ConnectionFactory.getConnection();
             PreparedStatement stm = conexao.prepareStatement("SELECT ID_BANCO FROM L_BANCO WHERE CD_BANCO = ?");) {
            stm.setInt(1, cdBanco);
            ResultSet set = stm.executeQuery();

            Long idBanco = null;
            if (set.next()) {
                idBanco = set.getLong("ID_BANCO");
            } else {
                throw new SQLException("Código do banco " + cdBanco + " não encontrado");
            }
            return idBanco;
        }
    }

    private Banco parseBanco(ResultSet result) throws SQLException {
        Long idBanco = result.getLong("id_banco");
        int cd_banco = result.getInt("cd_banco");
        String nm_banco = result.getString("nm_banco");

        return new Banco(idBanco, cd_banco, nm_banco);
    }

}
