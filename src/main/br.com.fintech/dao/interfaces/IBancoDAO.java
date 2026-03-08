package dao.interfaces;

import model.Banco;

import java.sql.SQLException;
import java.util.List;

public interface IBancoDAO {

    List<Banco> listar() throws SQLException;
    Long buscarIdBancoPorCodigo(int cdBanco) throws SQLException;
}
