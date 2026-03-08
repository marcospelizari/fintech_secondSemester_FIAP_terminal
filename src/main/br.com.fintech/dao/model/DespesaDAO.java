package dao.model;

import connection.ConnectionFactory;
import dao.interfaces.IDespesaDAO;
import model.Despesas;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DespesaDAO implements IDespesaDAO {

    @Override
    public void save(Despesas despesas) throws SQLException {
        try (Connection conexao = ConnectionFactory.getConnection();
             PreparedStatement stm = conexao.prepareStatement("INSERT INTO T_DESPESAS\n" +
                "(ID_DESPESAS, ID_USUARIO, ID_CATEGORIA ,DS_DESPESAS, VL_DESPESAS , DT_CRIACAO, ID_CONTA)\n" +
                "VALUES\n" +
                "(SEQ_DESPESAS.nextval, ?, ?, ?, ?, ?, ?)");) {
            stm.setLong(1, despesas.getIdUsuario());
            stm.setLong(2, despesas.getIdCategoria());
            stm.setString(3, despesas.getDescricaoDespesa());
            stm.setDouble(4, despesas.getValorDespesa());
            stm.setObject(5, despesas.getDataCriacao());
            stm.setLong(6, despesas.getIdConta());
            stm.executeUpdate();
        }
    }

    @Override
    public List<Despesas> listar() throws SQLException {
        try (Connection conexao = ConnectionFactory.getConnection();
             PreparedStatement stm = conexao.prepareStatement("SELECT * FROM T_DESPESAS");) {
            ResultSet result = stm.executeQuery();
            List<Despesas> lista = new ArrayList<>();
            while (result.next()) {
                lista.add(parseDespesas(result));
            }
            return lista;
        }
    }

    private Despesas parseDespesas(ResultSet result) throws SQLException {
        Long idDespesa = result.getLong("ID_DESPESAS");
        Long idUsuario = result.getLong("ID_USUARIO");
        Long idCategoria = result.getLong("ID_CATEGORIA");
        String descricaoDespesas = result.getString("DS_DESPESAS");
        double valorDespesas = result.getDouble("VL_DESPESAS");
        Long idConta = result.getLong("ID_CONTA");

        return new Despesas(idDespesa, idUsuario, idCategoria, descricaoDespesas, valorDespesas, idConta);
    }

}
