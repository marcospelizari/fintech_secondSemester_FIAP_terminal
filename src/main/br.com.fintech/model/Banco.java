package model;

public class Banco {
    private Long idBanco;
    private int codBanco;
    private String nomeBanco;

    public Banco(Long idBanco, int codBanco, String nomeBanco) {
        this.idBanco = idBanco;
        this.codBanco = codBanco;
        this.nomeBanco = nomeBanco;
    }

    public Long getIdBanco() {
        return idBanco;
    }

    public int getCodBanco() {
        return codBanco;
    }

    public String getNomeBanco() {
        return nomeBanco;
    }

    @Override
    public String toString() {
        return "Banco{" +
                "idBanco=" + idBanco +
                ", codBanco=" + codBanco +
                ", nomeBanco='" + nomeBanco + '\'' +
                '}';
    }
}
