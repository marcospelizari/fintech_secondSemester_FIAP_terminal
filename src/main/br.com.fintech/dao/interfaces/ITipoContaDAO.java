package dao.interfaces;

import model.TipoConta;

import java.sql.SQLException;
import java.util.List;

public interface ITipoContaDAO {
    List<TipoConta> listar() throws SQLException;
}
