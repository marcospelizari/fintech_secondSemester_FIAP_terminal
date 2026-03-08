package dao.model;

import connection.ConnectionFactory;
import model.Usuario;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class UsuarioDAO {

    public void save(Usuario usuario) throws SQLException {
        try (Connection conexao = ConnectionFactory.getConnection();
             PreparedStatement stm = conexao.prepareStatement("INSERT INTO T_USUARIO\n" +
                "(ID_USUARIO , NM_USUARIO, DS_EMAIL, DS_SENHA, DT_CRIACAO)\n" +
                "VALUES (SEQ_USUARIO.nextval, ?, ?, ?, ?)");) {
            stm.setString(1, usuario.getNome());
            stm.setString(2, usuario.getEmail());
            stm.setString(3, usuario.getSenha());
            stm.setObject(4, usuario.getData());
            stm.executeUpdate();
        }
    }

    public List<Usuario> listar() throws Exception {
        try (Connection conexao = ConnectionFactory.getConnection();
             PreparedStatement stm = conexao.prepareStatement("SELECT * FROM T_USUARIO");) {
            ResultSet result = stm.executeQuery();
            List<Usuario> lista = new ArrayList<>();
            while (result.next()) {
                lista.add(parseUsuario(result));
            }
            return lista;
        }
    }

    private Usuario parseUsuario(ResultSet result) throws Exception {
        Long id = result.getLong("ID_USUARIO");
        String nome = result.getString("NM_USUARIO");
        String email = result.getString("DS_EMAIL");

        return new Usuario(id, nome, email);
    }

}
