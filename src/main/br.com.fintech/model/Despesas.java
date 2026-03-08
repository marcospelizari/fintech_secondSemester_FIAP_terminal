package model;

import java.time.LocalDateTime;

public class Despesas {
    private Long idDespesas;
    private Long idUsuario;
    private Long idCategoria;
    private String descricaoDespesa;
    private double valorDespesa;
    private LocalDateTime dataCriacao = LocalDateTime.now();
    private Long idConta;

    public Despesas() {
    }

    public Despesas(Long idDespesas, Long idUsuario, Long idCategoria,
                    String descricaoDespesa, double valorDespesa, Long idConta) {
        this.idDespesas = idDespesas;
        this.idUsuario = idUsuario;
        this.idCategoria = idCategoria;
        this.descricaoDespesa = descricaoDespesa;
        this.valorDespesa = valorDespesa;
        this.dataCriacao = LocalDateTime.now();
        this.idConta = idConta;
    }

    public Despesas(Long idUsuario, Long idCategoria, String descricaoDespesa, double valorDespesa, Long idConta) {
        this.idUsuario = idUsuario;
        this.idCategoria = idCategoria;
        this.descricaoDespesa = descricaoDespesa;
        this.valorDespesa = valorDespesa;
        this.dataCriacao = LocalDateTime.now();
        this.idConta = idConta;
    }

    public Long getIdDespesas() {
        return idDespesas;
    }

    public void setIdDespesas(Long idDespesas) {
        this.idDespesas = idDespesas;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public Long getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Long idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getDescricaoDespesa() {
        return descricaoDespesa;
    }

    public void setDescricaoDespesa(String descricaoDespesa) {
        this.descricaoDespesa = descricaoDespesa;
    }

    public double getValorDespesa() {
        return valorDespesa;
    }

    public void setValorDespesa(double valorDespesa) {
        this.valorDespesa = valorDespesa;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public Long getIdConta() {
        return idConta;
    }

    public void setIdConta(Long idConta) {
        this.idConta = idConta;
    }

    @Override
    public String toString() {
        return "Despesas{" +
                "idDespesas=" + idDespesas +
                ", idUsuario=" + idUsuario +
                ", idCategoria=" + idCategoria +
                ", descricaoDespesa='" + descricaoDespesa + '\'' +
                ", valorDespesa=" + valorDespesa +
                ", dataCriacao=" + dataCriacao +
                ", idConta=" + idConta +
                '}';
    }
}
