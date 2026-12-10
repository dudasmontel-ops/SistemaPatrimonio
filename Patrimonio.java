
public class Patrimonio {

    private int id;
    private String nome;
    private String categoria;
    private String descricao;
    private String localizacao;
    private String situacao;
    private double valor;

    // Construtor
    public Patrimonio(String nome, String categoria,
                      String descricao, String localizacao,
                      String situacao, double valor) {

        this.nome = nome;
        this.categoria = categoria;
        this.descricao = descricao;
        this.localizacao = localizacao;
        this.situacao = situacao;
        this.valor = valor;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCategoria() {
        return categoria;
    }

    public String getDescricao() {
        return descricao;
    }

    public String getLocalizacao() {
        return localizacao;
    }

    public String getSituacao() {
        return situacao;
    }

    public double getValor() {
        return valor;
    }

    // Setters
    public void setId(int id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public void setLocalizacao(String localizacao) {
        this.localizacao = localizacao;
    }

    public void setSituacao(String situacao) {
        this.situacao = situacao;
    }

    public void setValor(double valor) {
        this.valor = valor;
    }
}
