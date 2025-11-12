package entidadeDados;

public class DadosGerais {
    private String tipoDeNotificacao;
    private String doenca;
    private String dataDaNotificacao;
    private String UF;
    private String municipioDeNotificacao;
    private String unidadeDeSaude;
    private String dataDeDiagnostico;

    public DadosGerais() {}

    public DadosGerais(String tipoDeNotificacao,
                       String doenca,
                       String dataDaNotificacao,
                       String UF,
                       String municipioDeNotificacao,
                       String unidadeDeSaude,
                       String dataDeDiagnostico) {

        this.tipoDeNotificacao = tipoDeNotificacao;
        this.doenca = doenca;
        this.dataDaNotificacao = dataDaNotificacao;
        this.UF = UF;
        this.municipioDeNotificacao = municipioDeNotificacao;
        this.unidadeDeSaude = unidadeDeSaude;
        this.dataDeDiagnostico = dataDeDiagnostico;

    }

    public String getTipoDeNotificacao() {
        return tipoDeNotificacao;
    }

    public void setTipoDeNotificacao(String tipoDeNotificacao) {
        this.tipoDeNotificacao = tipoDeNotificacao;
    }

    public String getDoenca() {
        return doenca;
    }

    public void setDoenca(String doenca) {
        this.doenca = doenca;
    }

    public String getDataDaNotificacao() {
        return dataDaNotificacao;
    }

    public void setDataDaNotificacao(String dataDaNotificacao) {
        this.dataDaNotificacao = dataDaNotificacao;
    }

    public String getUf() {
        return UF;
    }

    public void setUf(String uf) {
        this.UF = UF;
    }

    public String getMunicipioDeNotificacao() {
        return municipioDeNotificacao;
    }

    public void setMunicipioDeNotificacao(String municipioDeNotificacao) {
        this.municipioDeNotificacao = municipioDeNotificacao;
    }

    public String getUnidadeDeSaude() {
        return unidadeDeSaude;
    }

    public void setUnidadeDeSaude(String unidadeDeSaude) {
        this.unidadeDeSaude = unidadeDeSaude;
    }

    public String getDataDeDiagnostico() {
        return dataDeDiagnostico;
    }

    public void setDataDeDiagnostico(String dataDeDiagnostico) {
        this.dataDeDiagnostico = dataDeDiagnostico;
    }
}
