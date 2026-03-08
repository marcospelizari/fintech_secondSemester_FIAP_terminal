package service;

import dao.interfaces.*;
import model.*;

import java.sql.SQLException;
import java.util.List;

public class FintechService {
    private final IBancoDAO bancoDAO;
    private final IContaDAO contaDAO;
    private final ITipoContaDAO tipoContaDAO;
    private final IDespesaDAO despesaDAO;
    private final IRecebimentoDAO recebimentoDAO;
    private ICategoriaDAO categoriaDAO;

    public FintechService(IBancoDAO bancoDAO, IContaDAO contaDAO, ITipoContaDAO tipoContaDAO,
                          IDespesaDAO despesaDAO, IRecebimentoDAO recebimentoDAO, ICategoriaDAO categoriaDAO) {
        this.bancoDAO = bancoDAO;
        this.contaDAO = contaDAO;
        this.tipoContaDAO = tipoContaDAO;
        this.despesaDAO = despesaDAO;
        this.recebimentoDAO = recebimentoDAO;
        this.categoriaDAO = categoriaDAO;
    }

    public void cadastrarConta(int idBancoTemp, String agencia, String conta, int tpConta) throws SQLException {
        Long idBanco = bancoDAO.buscarIdBancoPorCodigo(idBancoTemp);
        Conta contaObj = new Conta(idBanco, agencia, conta, 28L ,tpConta);
        contaDAO.save(contaObj);
    }

    public void cadastrarDespesa(Long idCategoria, String descricao, double valor, Long idConta) throws SQLException {

        Despesas despesa = new Despesas(28L, idCategoria, descricao, valor, idConta);
        despesaDAO.save(despesa);
    }

    public void cadastrarRecebimento(Long idCategoria, String descricao, double valor, Long idConta) throws SQLException {
        Recebimento recebimento = new Recebimento(28L, idCategoria, descricao, valor, idConta);
        recebimentoDAO.save(recebimento);
    }

    public List<Banco> getBancos() throws SQLException {
        return bancoDAO.listar();
    }

    public List<TipoConta> getTipoConta() throws SQLException {
        return tipoContaDAO.listar();
    }

    public List<Conta> getContas() throws SQLException {
        return contaDAO.listar();
    }

    public List<TipoCategoria> getTipoCategorias(String tipo) throws SQLException {
        return categoriaDAO.listar(tipo);
    }

    public List<Despesas> getDespesas() throws SQLException {
        return despesaDAO.listar();
    }

    public List<Recebimento> getRecebimentos() throws SQLException {
        return recebimentoDAO.listar();
    }
}
