package dao.model;

import connection.ConnectionFactory;
import dao.interfaces.ICategoriaDAO;
import model.TipoCategoria;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

public class CategoriaDAO implements ICategoriaDAO {

    @Override
    public void save(TipoCategoria categoria) throws SQLException {
        try (Connection conexao = ConnectionFactory.getConnection();
             PreparedStatement stm = conexao.prepareStatement("INSERT INTO T_CATEGORIA\n" +
                "(ID_CATEGORIA, NM_CATEGORIA, TP_CATEGORIA)\n" +
                "VALUES (SEQ_CATEGORIA.nextval, ?, ?)");) {
            stm.setString(1, categoria.getNomeCategoria());
            stm.setString(2, categoria.getCategoria());
            stm.executeQuery();
        }
    }

    @Override
    public List<TipoCategoria> listar(String tpCategoria) throws SQLException {
        try (Connection conexao = ConnectionFactory.getConnection();
             PreparedStatement stm = conexao.prepareStatement("SELECT * FROM T_CATEGORIA WHERE TP_CATEGORIA = ?");) {
            stm.setString(1, tpCategoria);
            ResultSet result = stm.executeQuery();
            List<TipoCategoria> lista = new ArrayList<>();
            while (result.next()) {
                lista.add(parseCategoria(result));
            }
            return lista;
        }
    }

    private TipoCategoria parseCategoria(ResultSet resultSet) throws SQLException {
        Long idCategoria = resultSet.getLong("ID_CATEGORIA");
        String nomeCategoria = resultSet.getString("NM_CATEGORIA");
        String tipoCategoria = resultSet.getString("TP_CATEGORIA");

        return new TipoCategoria(idCategoria, nomeCategoria, tipoCategoria);
    }
}
