package dao.interfaces;

import model.Usuario;

import java.sql.SQLException;
import java.util.List;

public interface IUsuarioDAO {
    void save(Usuario usuario) throws SQLException;
    List<Usuario> listar() throws Exception;
}
