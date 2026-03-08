package model;

public class TipoConta {
    private int tpConta;
    private String nomeTipo;

    public TipoConta(int tpConta, String nomeTipo) {
        this.tpConta = tpConta;
        this.nomeTipo = nomeTipo;
    }

    public int getTpConta() {
        return tpConta;
    }

    public void setTpConta(int tpConta) {
        this.tpConta = tpConta;
    }

    public String getNomeTipo() {
        return nomeTipo;
    }

    public void setNomeTipo(String nomeTipo) {
        this.nomeTipo = nomeTipo;
    }
}
