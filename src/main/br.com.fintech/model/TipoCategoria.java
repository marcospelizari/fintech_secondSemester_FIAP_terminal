package model;

public class TipoCategoria {
    private Long idCategoria;
    private String nomeCategoria;
    private String categoria;

    public TipoCategoria() {
    }

    public TipoCategoria(Long idCategoria, String nomeCategoria, String categoria) {
        this.idCategoria = idCategoria;
        this.nomeCategoria = nomeCategoria;
        this.categoria = categoria;
    }

    public Long getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(Long idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNomeCategoria() {
        return nomeCategoria;
    }

    public void setNomeCategoria(String nomeCategoria) {
        this.nomeCategoria = nomeCategoria;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }
}
