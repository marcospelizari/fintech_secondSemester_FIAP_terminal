package dao.model;

import connection.ConnectionFactory;
import dao.interfaces.IRecebimentoDAO;
import model.Recebimento;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class RecebimentoDAO implements IRecebimentoDAO {

    @Override
    public void save(Recebimento recebimento) throws SQLException {
        try (Connection conexao = ConnectionFactory.getConnection();
             PreparedStatement stm = conexao.prepareStatement("INSERT INTO T_RECEBIMENTO\n" +
                "(ID_RECEBIMENTO, ID_USUARIO, ID_CATEGORIA ,DS_RECEBIMENTO, VL_RECEBIMENTO, DT_CRIACAO, ID_CONTA)\n" +
                "VALUES (SEQ_DESPESAS.nextval, ?, ?, ?, ?, ?, ?)");) {
            stm.setLong(1, recebimento.getIdUsuario());
            stm.setLong(2, recebimento.getIdCategoria());
            stm.setString(3, recebimento.getDescricaoRecebimento());
            stm.setDouble(4, recebimento.getValorRecebimento());
            stm.setObject(5, recebimento.getDataCriacao());
            stm.setLong(6, recebimento.getIdConta());
            stm.executeUpdate();
        }
    }

    @Override
    public List<Recebimento> listar() throws SQLException {
        try (Connection conexao = ConnectionFactory.getConnection();
             PreparedStatement stm = conexao.prepareStatement("SELECT * FROM T_RECEBIMENTO");) {
            ResultSet result = stm.executeQuery();
            List<Recebimento> lista = new ArrayList<>();
            while (result.next()) {
                lista.add(parseRecebimento(result));
            }
            return lista;
        }
    }

    private Recebimento parseRecebimento(ResultSet result) throws SQLException {
        Long idRecebimento = result.getLong("ID_RECEBIMENTO");
        Long idUsuario = result.getLong("ID_USUARIO");
        Long idCategoria = result.getLong("ID_CATEGORIA");
        String descricaoRecebimento = result.getString("DS_RECEBIMENTO");
        double valorRecebimento = result.getDouble("VL_RECEBIMENTO");
        Long idConta = result.getLong("ID_CONTA");

        return new Recebimento(idRecebimento, idUsuario, idCategoria, descricaoRecebimento, valorRecebimento, idConta);
    }
}
