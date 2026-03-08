package dao.interfaces;

import model.Conta;

import java.sql.SQLException;
import java.util.List;

public interface IContaDAO {
    void save(Conta conta) throws SQLException;
    List<Conta> listar() throws SQLException;
}
