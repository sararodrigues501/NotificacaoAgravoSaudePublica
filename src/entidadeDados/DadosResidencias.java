package entidadeDados;

public class DadosResidencias {
    private String uf;
    private String municipioDeResidenciae;
    private String distrito;
    private String bairro;
    private String logradouro;
    private Integer numero;
    private String complemento;
    private String geoCampo1;
    private String geoCampo2;
    private String pontoDeReferencia;
    private String cep;
    private String telefone;
    private String zona;
    private String pais;

    public DadosResidencias() {
    }

    public DadosResidencias(String uf,
                            String municipioDeResidenciae,
                            String distrito,
                            String bairro,
                            String logradouro,
                            Integer numero,
                            String complemento,
                            String geoCampo1,
                            String geoCampo2,
                            String pontoDeReferencia,
                            String cep,
                            String telefone,
                            String zona,
                            String pais) {

        this.uf = uf;
        this.municipioDeResidenciae = municipioDeResidenciae;
        this.distrito = distrito;
        this.bairro = bairro;
        this.logradouro = logradouro;
        this.numero = numero;
        this.complemento = complemento;
        this.geoCampo1 = geoCampo1;
        this.geoCampo2 = geoCampo2;
        this.pontoDeReferencia = pontoDeReferencia;
        this.cep = cep;
        this.telefone = telefone;
        this.zona = zona;
        this.pais = pais;
    }

    public String getUf() {
        return uf;
    }

    public void setUf(String uf) {
        this.uf = uf;
    }

    public String getMunicipioDeResidenciae() {
        return municipioDeResidenciae;
    }

    public void setMunicipioDeResidenciae(String municipioDeResidenciae) {
        this.municipioDeResidenciae = municipioDeResidenciae;
    }

    public String getDistrito() {
        return distrito;
    }

    public void setDistrito(String distrito) {
        this.distrito = distrito;
    }

    public String getBairro() {
        return bairro;
    }

    public void setBairro(String bairro) {
        this.bairro = bairro;
    }

    public String getLogradouro() {
        return logradouro;
    }

    public void setLogradouro(String logradouro) {
        this.logradouro = logradouro;
    }

    public Integer getNumero() {
        return numero;
    }

    public void setNumero(Integer numero) {
        this.numero = numero;
    }

    public String getComplemento() {
        return complemento;
    }

    public void setComplemento(String complemento) {
        this.complemento = complemento;
    }

    public String getGeoCampo1() {
        return geoCampo1;
    }

    public void setGeoCampo1(String geoCampo1) {
        this.geoCampo1 = geoCampo1;
    }

    public String getGeoCampo2() {
        return geoCampo2;
    }

    public void setGeoCampo2(String geoCampo2) {
        this.geoCampo2 = geoCampo2;
    }

    public String getPontoDeReferencia() {
        return pontoDeReferencia;
    }

    public void setPontoDeReferencia(String pontoDeReferencia) {
        this.pontoDeReferencia = pontoDeReferencia;
    }

    public String getCep() {
        return cep;
    }

    public void setCep(String cep) {
        this.cep = cep;
    }

    public String getTelefone() {
        return telefone;
    }

    public void setTelefone(String telefone) {
        this.telefone = telefone;
    }

    public String getZona() {
        return zona;
    }

    public void setZona(String zona) {
        this.zona = zona;
    }

    public String getPais() {
        return pais;
    }

    public void setPais(String pais) {
        this.pais = pais;
    }
}
