import java.sql.SQLException;

import java.util.Scanner;

import controller.FintechCLI;
import dao.interfaces.*;
import dao.model.*;
import service.FintechService;

public class App {

    // Só rodar
    public static void main(String[] args) throws SQLException {
        Scanner scanner = new Scanner(System.in);

        IBancoDAO bancoDAO = new BancoDAO();
        IContaDAO contaDAO = new ContaDAO();
        ITipoContaDAO tpContaDAO = new TipoContaDAO();
        IDespesaDAO despesaDAO = new DespesaDAO();
        IRecebimentoDAO recebimentoDAO = new RecebimentoDAO();
        ICategoriaDAO categoriaDAO = new CategoriaDAO();

        FintechService service = new FintechService(bancoDAO, contaDAO, tpContaDAO, despesaDAO, recebimentoDAO, categoriaDAO);

        FintechCLI cli = new FintechCLI(scanner, service);

        cli.iniciar();


    }

}
