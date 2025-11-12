package entidades;

import entidadeDados.DadosGerais;
import entidadeDados.DadosResidencias;
import entidadeDados.NotificacaoIndividual;
import enums.*;
import jdk.internal.icu.text.UnicodeSet;

import java.util.List;
import java.util.Scanner;

public class NotificacaoTuberculose extends Notificacao {
    private Integer numeroDoProntuario;
    private TipoEntrada tipoDeEntrada;
    private PopupulacoesEspeciais populacoesEspeciais;
    private BeneficiarioTransRendaGoverno beneficiarioTransRendaGoverno;
    private Forma formas;
    private SeExtrapulmonar casoEExtrapulmonar;
    private DoencasAgravosAssociados doencasAgravosAssociados;
    private BaciloscopiaEscarro baciloscopiaDeEscarro;
    private RadiografiaTorax radiografiaDeTorax;
    private Hiv hiv;
    private TerapiaAntirretroviralDuranteTratamentoTb terapiaAntirretroviralDuranteTratamentoTb;
    private Histopatologia histopatologia;
    private Cultura cultura;
    private TesteMolecularRapido testeMolecularRapidoTB;
    private TesteSensibilidade testeSensibilidade;
    private Integer dataInicioTratamentoAtual;
    private Integer totalDeContatosIdentificados;
    private String municipioUnidadeDeSaude;
    private String nome;
    private String funcao;
    private Integer codDaUnidSaude;
    private String assinatura;


    public NotificacaoTuberculose() {

    }

    public NotificacaoTuberculose(List<Notificacao> listaNotificoes) {
        super(listaNotificoes);
    }

    public NotificacaoTuberculose(DadosGerais dadosGerais,
                                  DadosResidencias dadosResidencias,
                                  NotificacaoIndividual notificacaoIndividual,
                                  List<Notificacao> listaNotificoes,
                                  Integer numeroDoProntuario,
                                  TipoEntrada tipoDeEntrada,
                                  PopupulacoesEspeciais populacoesEspeciais,
                                  BeneficiarioTransRendaGoverno beneficiarioTransRendaGoverno,
                                  Forma formas,
                                  SeExtrapulmonar casoEExtrapulmonar,
                                  DoencasAgravosAssociados doencasAgravosAssociados,
                                  BaciloscopiaEscarro baciloscopiaDeEscarro,
                                  RadiografiaTorax radiografiaDeTorax,
                                  Hiv hiv,
                                  TerapiaAntirretroviralDuranteTratamentoTb terapiaAntirretroviralDuranteTratamentoTb,
                                  Histopatologia histopatologia,
                                  Cultura cultura,
                                  TesteMolecularRapido testeMolecularRapidoTB,
                                  TesteSensibilidade testeSensibilidade,
                                  Integer dataInicioTratamentoAtual,
                                  Integer totalDeContatosIdentificados,
                                  String municipioUnidadeDeSaude,
                                  String nome,
                                  String funcao,
                                  Integer codDaUnidSaude,
                                  String assinatura) {

        super(dadosGerais, dadosResidencias, notificacaoIndividual, listaNotificoes
                );
        this.numeroDoProntuario = numeroDoProntuario;
        this.tipoDeEntrada = tipoDeEntrada;
        this.populacoesEspeciais = populacoesEspeciais;
        this.beneficiarioTransRendaGoverno = beneficiarioTransRendaGoverno;
        this.formas = formas;
        this.casoEExtrapulmonar = casoEExtrapulmonar;
        this.doencasAgravosAssociados = doencasAgravosAssociados;
        this.baciloscopiaDeEscarro = baciloscopiaDeEscarro;
        this.radiografiaDeTorax = radiografiaDeTorax;
        this.hiv = hiv;
        this.terapiaAntirretroviralDuranteTratamentoTb = terapiaAntirretroviralDuranteTratamentoTb;
        this.histopatologia = histopatologia;
        this.cultura = cultura;
        this.testeMolecularRapidoTB = testeMolecularRapidoTB;
        this.testeSensibilidade = testeSensibilidade;
        this.dataInicioTratamentoAtual = dataInicioTratamentoAtual;
        this.totalDeContatosIdentificados = totalDeContatosIdentificados;
        this.municipioUnidadeDeSaude = municipioUnidadeDeSaude;
        this.nome = nome;
        this.funcao = funcao;
        this.codDaUnidSaude = codDaUnidSaude;
        this.assinatura = assinatura;

    }

    public Integer getNumeroDoProntuario() {
        return numeroDoProntuario;
    }

    public void setNumeroDoProntuario(Integer numeroDoProntuario) {
        this.numeroDoProntuario = numeroDoProntuario;
    }

    public TipoEntrada getTipoDeEntrada() {
        return tipoDeEntrada;
    }

    public void setTipoDeEntrada(TipoEntrada tipoDeEntrada) {
        this.tipoDeEntrada = tipoDeEntrada;
    }

    public PopupulacoesEspeciais getPopulacoesEspeciais() {
        return populacoesEspeciais;
    }

    public void setPopulacoesEspeciais(PopupulacoesEspeciais populacoesEspeciais) {
        this.populacoesEspeciais = populacoesEspeciais;
    }

    public BeneficiarioTransRendaGoverno getBeneficiarioTransRendaGoverno() {
        return beneficiarioTransRendaGoverno;
    }

    public void setBeneficiarioTransRendaGoverno(BeneficiarioTransRendaGoverno beneficiarioTransRendaGoverno) {
        this.beneficiarioTransRendaGoverno = beneficiarioTransRendaGoverno;
    }

    public Forma getFormas() {
        return formas;
    }

    public void setFormas(Forma formas) {
        this.formas = formas;
    }

    public SeExtrapulmonar getCasoEExtrapulmonar() {
        return casoEExtrapulmonar;
    }

    public void setCasoEExtrapulmonar(SeExtrapulmonar casoEExtrapulmonar) {
        this.casoEExtrapulmonar = casoEExtrapulmonar;
    }

    public DoencasAgravosAssociados getDoencasAgravosAssociados() {
        return doencasAgravosAssociados;
    }

    public void setDoencasAgravosAssociados(DoencasAgravosAssociados doencasAgravosAssociados) {
        this.doencasAgravosAssociados = doencasAgravosAssociados;
    }

    public BaciloscopiaEscarro getBaciloscopiaDeEscarro() {
        return baciloscopiaDeEscarro;
    }

    public void setBaciloscopiaDeEscarro(BaciloscopiaEscarro baciloscopiaDeEscarro) {
        this.baciloscopiaDeEscarro = baciloscopiaDeEscarro;
    }

    public RadiografiaTorax getRadiografiaDeTorax() {
        return radiografiaDeTorax;
    }

    public void setRadiografiaDeTorax(RadiografiaTorax radiografiaDeTorax) {
        this.radiografiaDeTorax = radiografiaDeTorax;
    }

    public Hiv getHiv() {
        return hiv;
    }

    public void setHiv(Hiv hiv) {
        this.hiv = hiv;
    }

    public TerapiaAntirretroviralDuranteTratamentoTb getTerapiaAntirretroviralDuranteTratamentoTb() {
        return terapiaAntirretroviralDuranteTratamentoTb;
    }

    public void setTerapiaAntirretroviralDuranteTratamentoTb(TerapiaAntirretroviralDuranteTratamentoTb terapiaAntirretroviralDuranteTratamentoTb) {
        this.terapiaAntirretroviralDuranteTratamentoTb = terapiaAntirretroviralDuranteTratamentoTb;
    }

    public Histopatologia getHistopatologia() {
        return histopatologia;
    }

    public void setHistopatologia(Histopatologia histopatologia) {
        this.histopatologia = histopatologia;
    }

    public Cultura getCultura() {
        return cultura;
    }

    public void setCultura(Cultura cultura) {
        this.cultura = cultura;
    }

    public TesteMolecularRapido getTesteMolecularRapidoTB() {
        return testeMolecularRapidoTB;
    }

    public void setTesteMolecularRapidoTB(TesteMolecularRapido testeMolecularRapidoTB) {
        this.testeMolecularRapidoTB = testeMolecularRapidoTB;
    }

    public TesteSensibilidade getTesteSensibilidade() {
        return testeSensibilidade;
    }

    public void setTesteSensibilidade(TesteSensibilidade testeSensibilidade) {
        this.testeSensibilidade = testeSensibilidade;
    }

    public Integer getDataInicioTratamentoAtual() {
        return dataInicioTratamentoAtual;
    }

    public void setDataInicioTratamentoAtual(Integer dataInicioTratamentoAtual) {
        this.dataInicioTratamentoAtual = dataInicioTratamentoAtual;
    }

    public Integer getTotalDeContatosIdentificados() {
        return totalDeContatosIdentificados;
    }

    public void setTotalDeContatosIdentificados(Integer totalDeContatosIdentificados) {
        this.totalDeContatosIdentificados = totalDeContatosIdentificados;
    }

    public String getMunicipioUnidadeDeSaude() {
        return municipioUnidadeDeSaude;
    }

    public void setMunicipioUnidadeDeSaude(String municipioUnidadeDeSaude) {
        this.municipioUnidadeDeSaude = municipioUnidadeDeSaude;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getFuncao() {
        return funcao;
    }

    public void setFuncao(String funcao) {
        this.funcao = funcao;
    }

    public Integer getCodDaUnidSaude() {
        return codDaUnidSaude;
    }

    public void setCodDaUnidSaude(Integer codDaUnidSaude) {
        this.codDaUnidSaude = codDaUnidSaude;
    }

    public String getAssinatura() {
        return assinatura;
    }

    public void setAssinatura(String assinatura) {
        this.assinatura = assinatura;
    }

    public void registrarTuberculoso() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n=== REGISTRO DE NOTIFICAÇÃO DA TUBERCULOSE ===");

        System.out.print("Número do prontuário: ");
        this.numeroDoProntuario = sc.nextInt();
        sc.nextLine();

        while(true){
            try{
                System.out.print("Tipo de entrada: ");
                this.tipoDeEntrada = TipoEntrada.valueOf(sc.nextLine().toUpperCase());
                break;
            } catch (Exception e){
                System.out.println(e.getMessage());
            }
        }

        while(true){
            try{
                System.out.print("Populações especiais: ");
                this.populacoesEspeciais = PopupulacoesEspeciais.valueOf(sc.nextLine().toUpperCase());
                break;
            } catch (Exception e){
                System.out.println(e.getMessage());
            }
        }

        while(true){
            try{
                System.out.print("Beneficiário de programa de transferência de renda do governo: ");
                this.beneficiarioTransRendaGoverno = BeneficiarioTransRendaGoverno.valueOf(sc.nextLine().toUpperCase());
                break;
            } catch (Exception e){
                System.out.println(e.getMessage());
            }
        }

        while(true){
            try{
                System.out.print("Forma: ");
                this.formas = Forma.valueOf(sc.nextLine().toUpperCase());
                break;
            } catch (Exception e){
                System.out.println(e.getMessage());
            }
        }

        while(true){
            try{
                System.out.print("Se extrapulmonar: ");
                this.casoEExtrapulmonar = SeExtrapulmonar.valueOf(sc.nextLine().toUpperCase());
                break;
            } catch (Exception e){
                System.out.println(e.getMessage());
            }
        }

        while(true){
            try{
                System.out.print("Doenças e agravos associados: ");
                this.doencasAgravosAssociados = DoencasAgravosAssociados.valueOf(sc.nextLine().toUpperCase());
                break;
            } catch (Exception e){
                System.out.println(e.getMessage());
            }
        }

        while(true){
            try{
                System.out.print("Baciloscopia de escarro (Diagnóstico): ");
                this.baciloscopiaDeEscarro = BaciloscopiaEscarro.valueOf(sc.nextLine().toUpperCase());
                break;
            } catch (Exception e){
                System.out.println(e.getMessage());
            }
        }

        while(true){
            try{
                System.out.print("Radiografia de tórax: ");
                this.radiografiaDeTorax = RadiografiaTorax.valueOf(sc.nextLine().toUpperCase());
                break;
            } catch (Exception e){
                System.out.println(e.getMessage());
            }
        }

        while(true){
            try{
                System.out.print("HIV: ");
                this.hiv = Hiv.valueOf(sc.nextLine().toUpperCase());
                break;
            } catch (Exception e){
                System.out.println(e.getMessage());
            }
        }

        while(true){
            try{
                System.out.print("Terapia antirretroviral durante o tratamento para a TB: ");
                this.terapiaAntirretroviralDuranteTratamentoTb = TerapiaAntirretroviralDuranteTratamentoTb.valueOf(sc.nextLine().toUpperCase());
                break;
            } catch (Exception e){
                System.out.println(e.getMessage());
            }
        }

        while(true){
            try{
                System.out.print("Histopatologia: ");
                this.histopatologia = Histopatologia.valueOf(sc.nextLine().toUpperCase());
                break;
            } catch (Exception e){
                System.out.println(e.getMessage());
            }
        }

        while(true){
            try{
                System.out.print("Cultura: ");
                this.cultura = Cultura.valueOf(sc.nextLine().toUpperCase());
                break;
            } catch (Exception e){
                System.out.println(e.getMessage());
            }
        }

        while(true){
            try{
                System.out.print("Teste molecular rápido TB (TMR-TB): ");
                this.testeMolecularRapidoTB = TesteMolecularRapido.valueOf(sc.nextLine().toUpperCase());
                break;
            } catch (Exception e){
                System.out.println(e.getMessage());
            }
        }

        while(true){
            try{
                System.out.print("Teste de sensibilidade: ");
                this.testeSensibilidade = TesteSensibilidade.valueOf(sc.nextLine().toUpperCase());
                break;
            } catch (Exception e){
                System.out.println(e.getMessage());
            }
        }


        System.out.print("Data de início do tratamento atual (AAAA): ");
        this.dataInicioTratamentoAtual = sc.nextInt();
        sc.nextLine();

        System.out.print("Total de contatos identificados: ");
        this.totalDeContatosIdentificados = sc.nextInt();
        sc.nextLine();

        System.out.print("Município da unidade de saúde: ");
        this.municipioUnidadeDeSaude = sc.nextLine();

        System.out.print("Nome do responsável: ");
        this.nome = sc.nextLine();

        System.out.print("Função: ");
        this.funcao = sc.nextLine();

        System.out.print("Código da unidade de saúde: ");
        this.codDaUnidSaude = sc.nextInt();
        sc.nextLine();

        System.out.print("Assinatura: ");
        this.assinatura = sc.nextLine();

        listaNotificoes.add(this);

        System.out.println("\n=== REGISTRO CONCLUÍDO COM SUCESSO ===");
    }

}

