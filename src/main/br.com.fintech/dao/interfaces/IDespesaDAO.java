package dao.interfaces;

import model.Despesas;

import java.sql.SQLException;
import java.util.List;

public interface IDespesaDAO {
    void save(Despesas despesas) throws SQLException;
    List<Despesas> listar() throws SQLException;
}
