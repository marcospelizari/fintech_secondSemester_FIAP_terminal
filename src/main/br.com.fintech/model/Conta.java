package model;

public class Conta {
    private Long idConta;
    private Long idBanco;
    private String numeroAgencia;
    private String numeroConta;
    private Long idUsuario;
    private int tpConta;

    public Conta() {
    }

    public Conta(Long idConta, Long idBanco, String numeroAgencia, String numeroConta, Long idUsuario, int tpConta) {
        this.idConta = idConta;
        this.idBanco = idBanco;
        this.numeroAgencia = numeroAgencia;
        this.numeroConta = numeroConta;
        this.idUsuario = idUsuario;
        this.tpConta = tpConta;
    }

    public Conta(Long idBanco, String numeroAgencia, String numeroConta, Long idUsuario, int tpConta) {
        this.idBanco = idBanco;
        this.numeroAgencia = numeroAgencia;
        this.numeroConta = numeroConta;
        this.idUsuario = idUsuario;
        this.tpConta = tpConta;
    }

    public Long getIdConta() {
        return idConta;
    }

    public void setIdConta(Long idConta) {
        this.idConta = idConta;
    }

    public Long getIdBanco() {
        return idBanco;
    }

    public void setIdBanco(Long idBanco) {
        this.idBanco = idBanco;
    }

    public String getNumeroAgencia() {
        return numeroAgencia;
    }

    public void setNumeroAgencia(String numeroAgencia) {
        this.numeroAgencia = numeroAgencia;
    }

    public String getNumeroConta() {
        return numeroConta;
    }

    public void setNumeroConta(String numeroConta) {
        this.numeroConta = numeroConta;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public int getTpConta() {
        return tpConta;
    }

    public void setTpConta(int tpConta) {
        this.tpConta = tpConta;
    }

    @Override
    public String toString() {
        return "Conta{" +
                "idConta=" + idConta +
                ", idBanco=" + idBanco +
                ", numeroAgencia='" + numeroAgencia + '\'' +
                ", numeroConta='" + numeroConta + '\'' +
                ", idUsuario=" + idUsuario +
                ", tpConta=" + tpConta +
                '}';
    }
}
