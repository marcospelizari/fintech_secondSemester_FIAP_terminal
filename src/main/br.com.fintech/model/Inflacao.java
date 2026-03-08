package model;

import java.time.LocalDateTime;

public class Inflacao {
    private Long idInflacao;
    private Long idUsuario;
    private double vlInflacao;
    private LocalDateTime dataInflacao;
    private double ipca;
    private LocalDateTime data;

    public Inflacao() {
    }

    public Inflacao(Long idInflacao, Long idUsuario, double vlInflacao, LocalDateTime dataInflacao, double ipca, LocalDateTime data) {
        this.idInflacao = idInflacao;
        this.idUsuario = idUsuario;
        this.vlInflacao = vlInflacao;
        this.dataInflacao = dataInflacao;
        this.ipca = ipca;
        this.data = data;
    }

    public Long getIdInflacao() {
        return idInflacao;
    }

    public void setIdInflacao(Long idInflacao) {
        this.idInflacao = idInflacao;
    }

    public Long getIdUsuario() {
        return idUsuario;
    }

    public void setIdUsuario(Long idUsuario) {
        this.idUsuario = idUsuario;
    }

    public double getVlInflacao() {
        return vlInflacao;
    }

    public void setVlInflacao(double vlInflacao) {
        this.vlInflacao = vlInflacao;
    }

    public LocalDateTime getDataInflacao() {
        return dataInflacao;
    }

    public void setDataInflacao(LocalDateTime dataInflacao) {
        this.dataInflacao = dataInflacao;
    }

    public double getIpca() {
        return ipca;
    }

    public void setIpca(double ipca) {
        this.ipca = ipca;
    }

    public LocalDateTime getData() {
        return data;
    }

    public void setData(LocalDateTime data) {
        this.data = data;
    }
}
