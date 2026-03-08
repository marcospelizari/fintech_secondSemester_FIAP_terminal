package dao.interfaces;

import model.Recebimento;

import java.sql.SQLException;
import java.util.List;

public interface IRecebimentoDAO {
    void save(Recebimento recebimento) throws SQLException;
    List<Recebimento> listar() throws SQLException;
}
