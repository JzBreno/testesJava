package inventario;

public class Produto {

    private Long id;
    private String nome;
    private String codigoRFID;
    private String localizacao;
    private boolean estado; //ativo(true) desativado(false)

    public Produto() {
    }

    public Produto(Long id, String nome, String codigoRFID, String localizacao, boolean estado) {
        this.id = id;
        this.nome = nome;
        this.codigoRFID = codigoRFID;
        this.localizacao = localizacao;
        this.estado = estado;
    }

    @Override
    public String toString() {
        return "Produto{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", codigoRFID='" + codigoRFID + '\'' +
                ", localizacao='" + localizacao + '\'' +
                ", estado=" + estado +
                '}';
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public String getCodigoRFID() {
        return codigoRFID;
    }

    public void setCodigoRFID(String codigoRFID) {
        this.codigoRFID = codigoRFID;
    }

    public boolean isEstado() {
        return estado;
    }

    public void setEstado(boolean estado) {
        this.estado = estado;
    }
}
