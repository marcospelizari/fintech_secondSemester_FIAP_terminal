package dao.model;

import connection.ConnectionFactory;
import dao.interfaces.ITipoContaDAO;
import model.TipoConta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class TipoContaDAO implements ITipoContaDAO {

    @Override
    public List<TipoConta> listar() throws SQLException {
        try (Connection conexao = ConnectionFactory.getConnection();
             PreparedStatement stm = conexao.prepareStatement("SELECT * FROM TP_CONTA");) {
            ResultSet result = stm.executeQuery();
            List<TipoConta> lista = new ArrayList<>();
            while (result.next()) {
                lista.add(parseCategoria(result));
            }
            return lista;
        }
    }

    private TipoConta parseCategoria(ResultSet resultSet) throws SQLException {
        int tpConta = resultSet.getInt("TP_CONTA");
        String nmTipo = resultSet.getString("NM_TIPO");

        return new TipoConta(tpConta, nmTipo);
    }
}
