package dao.interfaces;

import model.TipoCategoria;

import java.sql.SQLException;
import java.util.List;

public interface ICategoriaDAO {
    void save(TipoCategoria categoria) throws SQLException;
    List<TipoCategoria> listar(String tpCategoria) throws SQLException;
}
