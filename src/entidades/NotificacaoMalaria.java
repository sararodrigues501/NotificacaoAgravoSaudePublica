package entidades;
import entidadeDados.DadosGerais;
import entidadeDados.DadosResidencias;
import entidadeDados.NotificacaoIndividual;
import enums.*;

import java.util.List;
import java.util.Scanner;

public class NotificacaoMalaria extends Notificacao {
    private TipoLamina tipoLamina;
    private String dataInvestigacao;
    private String ocupacao;
    private String principalAtividade;
    private String sintomas;
    private String dataDeExame;
    private String resultadoExame;
    private String parasitosPorMM;
    private String parasitemiaEmCruzes;
    private String esquemaTratamentoMalaria;
    private String dataInicioTratamento;
    private String classificacaoFinal;
    private String casoAutoctoneMunicipioResidencia;
    private String ufDeInfccao;
    private String paisProvavelInfeccao;
    private String municipioProvavelInfeccao;
    private String distrito;
    private String bairro;
    private String localizacaoProvavelInfeccao;
    private String DataEncerramento;

    public NotificacaoMalaria() {
    }

    public NotificacaoMalaria(List<Notificacao> listaNotificoes) {
        super(listaNotificoes);
    }

    public NotificacaoMalaria(String dataInvestigacao,
                              String ocupacao,
                              String principalAtividade,
                              TipoLamina tipoLamina,
                              String sintomas,
                              String dataDeExame,
                              String resultadoExame,
                              String parasitosPorMM,
                              String parasitemiaEmCruzes,
                              String esquemaTratamentoMalaria,
                              String dataInicioTratamento,
                              String classificacaoFinal,
                              String casoAutoctoneMunicipioResidencia,
                              String ufDeInfccao,
                              String paisProvavelInfeccao,
                              String municipioProvavelInfeccao,
                              String distrito,
                              String bairro,
                              String localizacaoProvavelInfeccao,
                              String DataEncerramento,
                              List<Notificacao> listaNotificoes,
                              DadosGerais dadosGerais,
                              DadosResidencias dadosResidencias,
                              NotificacaoIndividual notificacaoIndividual) {

        super(dadosGerais, dadosResidencias, notificacaoIndividual, listaNotificoes);

        this.dataInvestigacao = dataInvestigacao;
        this.ocupacao = ocupacao;
        this.principalAtividade = principalAtividade;
        this.tipoLamina = tipoLamina;
        this.sintomas = sintomas;
        this.dataDeExame = dataDeExame;
        this.resultadoExame = resultadoExame;
        this.parasitosPorMM = parasitosPorMM;
        this.parasitemiaEmCruzes = parasitemiaEmCruzes;
        this.esquemaTratamentoMalaria = esquemaTratamentoMalaria;
        this.dataInicioTratamento = dataInicioTratamento;
        this.classificacaoFinal = classificacaoFinal;
        this.casoAutoctoneMunicipioResidencia = casoAutoctoneMunicipioResidencia;
        this.ufDeInfccao = ufDeInfccao;
        this.paisProvavelInfeccao = paisProvavelInfeccao;
        this.municipioProvavelInfeccao = municipioProvavelInfeccao;
        this.distrito = distrito;
        this.bairro = bairro;
        this.localizacaoProvavelInfeccao = localizacaoProvavelInfeccao;
        this.DataEncerramento = DataEncerramento;
        this.listaNotificoes = listaNotificoes;
    }

    public TipoLamina getTipoLamina() {
        return tipoLamina;
    }

    public void setTipoLamina(TipoLamina tipoLamina) {
        this.tipoLamina = tipoLamina;
    }

    public String getDataInvestigacao() {
        return dataInvestigacao;
    }

    public void setDataInvestigacao(String dataInvestigacao) {
        this.dataInvestigacao = dataInvestigacao;
    }

    public String getOcupacao() {
        return ocupacao;
    }

    public void setOcupacao(String ocupacao) {
        this.ocupacao = ocupacao;
    }

    public String getPrincipalAtividade() {
        return principalAtividade;
    }

    public void setPrincipalAtividade(String principalAtividade) {
        this.principalAtividade = principalAtividade;
    }

    public String getSintomas() {
        return sintomas;
    }

    public void setSintomas(String sintomas) {
        this.sintomas = sintomas;
    }

    public String getDataDeExame() {
        return dataDeExame;
    }

    public void setDataDeExame(String dataDeExame) {
        this.dataDeExame = dataDeExame;
    }

    public String getResultadoExame() {
        return resultadoExame;
    }

    public void setResultadoExame(String resultadoExame) {
        this.resultadoExame = resultadoExame;
    }

    public String getParasitosPorMM() {
        return parasitosPorMM;
    }

    public void setParasitosPorMM(String parasitosPorMM) {
        this.parasitosPorMM = parasitosPorMM;
    }

    public String getParasitemiaEmCruzes() {
        return parasitemiaEmCruzes;
    }

    public void setParasitemiaEmCruzes(String parasitemiaEmCruzes) {
        this.parasitemiaEmCruzes = parasitemiaEmCruzes;
    }

    public String getEsquemaTratamentoMalaria() {
        return esquemaTratamentoMalaria;
    }

    public void setEsquemaTratamentoMalaria(String esquemaTratamentoMalaria) {
        this.esquemaTratamentoMalaria = esquemaTratamentoMalaria;
    }

    public String getDataInicioTratamento() {
        return dataInicioTratamento;
    }

    public void setDataInicioTratamento(String dataInicioTratamento) {
        this.dataInicioTratamento = dataInicioTratamento;
    }

    public String getClassificacaoFinal() {
        return classificacaoFinal;
    }

    public void setClassificacaoFinal(String classificacaoFinal) {
        this.classificacaoFinal = classificacaoFinal;
    }

    public String getCasoAutoctoneMunicipioResidencia() {
        return casoAutoctoneMunicipioResidencia;
    }

    public void setCasoAutoctoneMunicipioResidencia(String casoAutoctoneMunicipioResidencia) {
        this.casoAutoctoneMunicipioResidencia = casoAutoctoneMunicipioResidencia;
    }

    public String getUfDeInfccao() {
        return ufDeInfccao;
    }

    public void setUfDeInfccao(String ufDeInfccao) {
        this.ufDeInfccao = ufDeInfccao;
    }

    public String getPaisProvavelInfeccao() {
        return paisProvavelInfeccao;
    }

    public void setPaisProvavelInfeccao(String paisProvavelInfeccao) {
        this.paisProvavelInfeccao = paisProvavelInfeccao;
    }

    public String getMunicipioProvavelInfeccao() {
        return municipioProvavelInfeccao;
    }

    public void setMunicipioProvavelInfeccao(String municipioProvavelInfeccao) {
        this.municipioProvavelInfeccao = municipioProvavelInfeccao;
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

    public String getLocalizacaoProvavelInfeccao() {
        return localizacaoProvavelInfeccao;
    }

    public void setLocalizacaoProvavelInfeccao(String localizacaoProvavelInfeccao) {
        this.localizacaoProvavelInfeccao = localizacaoProvavelInfeccao;
    }

    public String getDataEncerramento() {
        return DataEncerramento;
    }

    public void setDataEncerramento(String dataEncerramento) {
        DataEncerramento = dataEncerramento;
    }

    public void registrarMalaria() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n=== REGISTRO DE NOTIFICAÇÃO DE MALARIA ===");

        System.out.print("Data de Investigação: ");
        this.dataInvestigacao = sc.nextLine();
        sc.nextLine();

        System.out.print("Ocupação: ");
        this.ocupacao = sc.nextLine();

        System.out.print("Principal Atividade: ");
        this.principalAtividade = sc.nextLine();

        while(true){
            try{
                System.out.print("Tipo de Lâmina: ");
                this.tipoLamina = TipoLamina.valueOf(sc.nextLine().toUpperCase());
                break;
            } catch (Exception e){
                System.out.println(e.getMessage());
            }
        }

        System.out.print("Sintomas: ");
        this.sintomas = sc.nextLine();

        System.out.print("Data de Exame: ");
        this.dataDeExame = sc.nextLine();
        sc.nextLine();

        System.out.print("Resultado do Exame: ");
        this.resultadoExame = sc.nextLine();

        System.out.print("Parasitos por MM³: ");
        this.parasitosPorMM = sc.nextLine();

        System.out.print("Parasitemia em Cruzes: ");
        this.parasitemiaEmCruzes = sc.nextLine();

        System.out.print("Esquema de Tratamento Malária: ");
        this.esquemaTratamentoMalaria = sc.nextLine();


        System.out.print("Data Início do Tratamento: ");
        this.dataInicioTratamento = sc.nextLine();
        sc.nextLine();

        System.out.print("Classificação Final: ");
        this.classificacaoFinal = sc.nextLine();

        System.out.print("Caso Autóctone Município Residência: ");
        this.casoAutoctoneMunicipioResidencia =  sc.nextLine().toUpperCase();

        System.out.print("UF de Infecção: ");
        this.ufDeInfccao = sc.nextLine();

        System.out.print("País Provável de Infecção: ");
        this.paisProvavelInfeccao = sc.nextLine();

        System.out.print("Município Provável de Infecção: ");
        this.municipioProvavelInfeccao = sc.nextLine();

        System.out.print("Distrito: ");
        this.distrito = sc.nextLine();

        System.out.print("Bairro: ");
        this.bairro = sc.nextLine();

        System.out.print("Localização Provável de Infecção: ");
        this.localizacaoProvavelInfeccao = sc.nextLine();

        System.out.print("Data de Encerramento: ");
        this.DataEncerramento = sc.nextLine();
        sc.nextLine();

        listaNotificoes.add(this);
        System.out.println("\n=== REGISTRO CONCLUÍDO COM SUCESSO ===");
    }

}

