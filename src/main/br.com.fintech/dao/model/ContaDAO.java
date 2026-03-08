package dao.model;

import connection.ConnectionFactory;
import dao.interfaces.IContaDAO;
import model.Conta;
import oracle.sql.TRANSDUMP;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class ContaDAO implements IContaDAO {

    @Override
    public void save(Conta conta) throws SQLException {
        try (Connection conexao = ConnectionFactory.getConnection();
             PreparedStatement stm = conexao.prepareStatement("INSERT INTO T_CONTA\n" +
                     "(ID_CONTA, ID_BANCO, NM_AGENCIA, NM_CONTA, ID_USUARIO,TP_CONTA)\n" +
                     "VALUES (SEQ_CONTA.nextval, ?, ?, ?, ?, ?)",
                     new String[] {"ID_CONTA"});) {

            stm.setLong(1, conta.getIdBanco());
            stm.setString(2, conta.getNumeroAgencia());
            stm.setString(3, conta.getNumeroConta());
            stm.setLong(4, conta.getIdUsuario());
            stm.setInt(5, conta.getTpConta());
            stm.executeUpdate();

            try (ResultSet keys = stm.getGeneratedKeys()) {
                if (keys.next()) {
                    Long idConta = keys.getLong(1);
                    conta.setIdConta(idConta);
                } else {
                    throw new SQLException("Falha ao recuperar o ID");
                }
            }

        }
    }

    @Override
    public List<Conta> listar() throws SQLException {
        try (Connection conexao = ConnectionFactory.getConnection();
             PreparedStatement stm = conexao.prepareStatement("SELECT * FROM T_CONTA");) {
            ResultSet result = stm.executeQuery();
            List<Conta> lista = new ArrayList<>();
            while (result.next()) {
                lista.add(parseConta(result));
            }
            return lista;
        }
    }

    private Conta parseConta(ResultSet result) throws SQLException {
        Long id = result.getLong("ID_CONTA");
        Long idBanco = result.getLong("ID_BANCO");
        String numeroAgencia = result.getString("NM_AGENCIA");
        String nome = result.getString("NM_CONTA");
        Long idUsuario = result.getLong("ID_USUARIO");
        int tipoConta = result.getInt("TP_CONTA");

        return new Conta(id, idBanco, numeroAgencia, nome, idUsuario, tipoConta);
    }
}
