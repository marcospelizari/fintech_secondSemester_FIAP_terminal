package model;

import java.time.LocalDateTime;

public class Recebimento {
    private Long idDRecebimento;
    private Long idUsuario;
    private Long idCategoria;
    private String descricaoRecebimento;
    private double valorRecebimento;
    private LocalDateTime dataCriacao;
    private Long idConta;

    public Recebimento() {
    }

    public Recebimento(Long idDRecebimento, Long idUsuario, Long idCategoria,
                       String descricaoRecebimento, double valorRecebimento,
                       Long idConta) {
        this.idDRecebimento = idDRecebimento;
        this.idUsuario = idUsuario;
        this.idCategoria = idCategoria;
        this.descricaoRecebimento = descricaoRecebimento;
        this.valorRecebimento = valorRecebimento;
        this.dataCriacao = LocalDateTime.now();
        this.idConta = idConta;
    }

    public Recebimento(Long idUsuario, Long idCategoria, String descricaoRecebimento,
                       double valorRecebimento, Long idConta) {
        this.idUsuario = idUsuario;
        this.idCategoria = idCategoria;
        this.descricaoRecebimento = descricaoRecebimento;
        this.valorRecebimento = valorRecebimento;
        this.dataCriacao = LocalDateTime.now();
        this.idConta = idConta;
    }

    public Long getIdDRecebimento() {
        return idDRecebimento;
    }

    public void setIdDRecebimento(Long idDRecebimento) {
        this.idDRecebimento = idDRecebimento;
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

    public String getDescricaoRecebimento() {
        return descricaoRecebimento;
    }

    public void setDescricaoRecebimento(String descricaoRecebimento) {
        this.descricaoRecebimento = descricaoRecebimento;
    }

    public double getValorRecebimento() {
        return valorRecebimento;
    }

    public void setValorRecebimento(double valorRecebimento) {
        this.valorRecebimento = valorRecebimento;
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
        return "Recebimento{" +
                "idDRecebimento=" + idDRecebimento +
                ", idUsuario=" + idUsuario +
                ", idCategoria=" + idCategoria +
                ", descricaoRecebimento='" + descricaoRecebimento + '\'' +
                ", valorRecebimento=" + valorRecebimento +
                ", dataCriacao=" + dataCriacao +
                ", idConta=" + idConta +
                '}';
    }
}
