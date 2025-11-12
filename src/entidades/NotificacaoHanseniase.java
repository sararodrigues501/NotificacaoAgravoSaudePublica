package entidades;

import entidadeDados.DadosGerais;
import entidadeDados.DadosResidencias;
import entidadeDados.NotificacaoIndividual;
import enums.*;
import java.util.Scanner;
import java.util.List;

public class NotificacaoHanseniase extends Notificacao {
    private Integer numeroProntuario;
    private  String ocupacao;
    private  Integer numeroDeLesoesCutana;
    private Integer  formaClinica;
    private  String classificacaoOperacao;
    private  Integer numeroDeNervosAfetados;
    private GrauIncapacidade avlDeGrauDeIncaFisica;
    private GrauIncapacidade grauDeIncapacidadeFisicaDiagnostico;
    private ModoEntrada modoDeEntrada;
    private DeteccaoCasoNovo modoDeteccaoCasoNovo;
    private Baciloscopia baciloscopia;
    private String dataInicioTratamento;
    private TerapeuticoInicial esquemaTerapeuticoInicial;
    private Integer numeroContatosRegistrados;
    private DadosGerais gerais;
    private DadosResidencias residencias;
    private NotificacaoIndividual notificacaoIndividual;

    public NotificacaoHanseniase() {
    }

    public NotificacaoHanseniase(List<Notificacao> listaNotificoes) {
        super(listaNotificoes);
    }

    public NotificacaoHanseniase(Integer numeroProntuario,
                                 String ocupacao,
                                 Integer numeroDeLesoesCutana,
                                 Integer formaClinica,
                                 String classificacaoOperacao,
                                 Integer numeroDeNervosAfetados,
                                 GrauIncapacidade avlDeGrauDeIncaFisicaDiagnostico,
                                 ModoEntrada modoDeEntrada,
                                 DeteccaoCasoNovo modoDeteccaoCasoNovo,
                                 Baciloscopia baciloscopia,
                                 String dataInicioTratamento,
                                 TerapeuticoInicial esquemaTerapeuticoInicial,
                                 Integer numeroContatosRegistrados,
                                 DadosGerais gerais,
                                 DadosResidencias residenciais,
                                 NotificacaoIndividual notificacaoIndividual,
                                 List<Notificacao> listaNotificoes ) {

        super(gerais, residenciais, notificacaoIndividual, listaNotificoes);

            this.numeroProntuario = numeroProntuario;
            this.ocupacao = ocupacao;
            this.numeroDeLesoesCutana = numeroDeLesoesCutana;
            this.formaClinica = formaClinica;
            this.classificacaoOperacao = classificacaoOperacao;
            this.numeroDeNervosAfetados = numeroDeNervosAfetados;
            this.avlDeGrauDeIncaFisica = avlDeGrauDeIncaFisicaDiagnostico;
            this.modoDeEntrada = modoDeEntrada;
            this.modoDeteccaoCasoNovo = modoDeteccaoCasoNovo;
            this.baciloscopia = baciloscopia;
            this.dataInicioTratamento = dataInicioTratamento;
            this.esquemaTerapeuticoInicial = esquemaTerapeuticoInicial;
            this.numeroContatosRegistrados = numeroContatosRegistrados;
            this.gerais = gerais;
            this.residencias = residenciais;
            this.notificacaoIndividual = notificacaoIndividual ;

    }

    public Integer getNumeroProntuario() {
        return numeroProntuario;
    }

    public void setNumeroProntuario(Integer numeroProntuario) {
        this.numeroProntuario = numeroProntuario;
    }

    public String getOcupacao() {
        return ocupacao;
    }

    public void setOcupacao(String ocupacao) {
        this.ocupacao = ocupacao;
    }

    public Integer getNumeroDeLesoesCutana() {
        return numeroDeLesoesCutana;
    }

    public void setNumeroDeLesoesCutana(Integer numeroDeLesoesCutana) {
        this.numeroDeLesoesCutana = numeroDeLesoesCutana;
    }

    public Integer getFormaClinica() {
        return formaClinica;
    }

    public void setFormaClinica(Integer formaClinica) {
        this.formaClinica = formaClinica;
    }

    public String getClassificacaoOperacao() {
        return classificacaoOperacao;
    }

    public void setClassificacaoOperacao(String classificacaoOperacao) {
        this.classificacaoOperacao = classificacaoOperacao;
    }

    public Integer getNumeroDeNervosAfetados() {
        return numeroDeNervosAfetados;
    }

    public void setNumeroDeNervosAfetados(Integer numeroDeNervosAfetados) {
        this.numeroDeNervosAfetados = numeroDeNervosAfetados;
    }

    public GrauIncapacidade getAvlDeGrauDeIncaFisica() {
        return avlDeGrauDeIncaFisica;
    }

    public void setAvlDeGrauDeIncaFisica(GrauIncapacidade avlDeGrauDeIncaFisica) {
        this.avlDeGrauDeIncaFisica = avlDeGrauDeIncaFisica;
    }

    public GrauIncapacidade getGrauDeIncapacidadeFisicaDiagnostico() {
        return grauDeIncapacidadeFisicaDiagnostico;
    }

    public void setGrauDeIncapacidadeFisicaDiagnostico(GrauIncapacidade grauDeIncapacidadeFisicaDiagnostico) {
        this.grauDeIncapacidadeFisicaDiagnostico = grauDeIncapacidadeFisicaDiagnostico;
    }

    public ModoEntrada getModoDeEntrada() {
        return modoDeEntrada;
    }

    public void setModoDeEntrada(ModoEntrada modoDeEntrada) {
        this.modoDeEntrada = modoDeEntrada;
    }

    public DeteccaoCasoNovo getModoDeteccaoCasoNovo() {
        return modoDeteccaoCasoNovo;
    }

    public void setModoDeteccaoCasoNovo(DeteccaoCasoNovo modoDeteccaoCasoNovo) {
        this.modoDeteccaoCasoNovo = modoDeteccaoCasoNovo;
    }

    public Baciloscopia getBaciloscopia() {
        return baciloscopia;
    }

    public void setBaciloscopia(Baciloscopia baciloscopia) {
        this.baciloscopia = baciloscopia;
    }

    public String getDataInicioTratamento() {
        return dataInicioTratamento;
    }

    public void setDataInicioTratamento(String dataInicioTratamento) {
        this.dataInicioTratamento = dataInicioTratamento;
    }

    public TerapeuticoInicial getEsquemaTerapeuticoInicial() {
        return esquemaTerapeuticoInicial;
    }

    public void setEsquemaTerapeuticoInicial(TerapeuticoInicial esquemaTerapeuticoInicial) {
        this.esquemaTerapeuticoInicial = esquemaTerapeuticoInicial;
    }

    public Integer getNumeroContatosRegistrados() {
        return numeroContatosRegistrados;
    }

    public void setNumeroContatosRegistrados(Integer numeroContatosRegistrados) {
        this.numeroContatosRegistrados = numeroContatosRegistrados;
    }

    public DadosGerais getGerais() {
        return gerais;
    }

    public void setGerais(DadosGerais gerais) {
        this.gerais = gerais;
    }

    public DadosResidencias getResidencias() {
        return residencias;
    }

    public void setResidencias(DadosResidencias residencias) {
        this.residencias = residencias;
    }

    @Override
    public NotificacaoIndividual getNotificacaoIndividual() {
        return notificacaoIndividual;
    }

    @Override
    public void setNotificacaoIndividual(NotificacaoIndividual notificacaoIndividual) {
        this.notificacaoIndividual = notificacaoIndividual;
    }

    public void registrarHanseniase() {
        Scanner sc = new Scanner(System.in);

        System.out.println("\n=== REGISTRO DE NOTIFICAÇÃO DE HANSENÍASE ===");

        System.out.print("Número do prontuário: ");
        this.numeroProntuario = sc.nextInt();
        sc.nextLine();

        System.out.print("Ocupação: ");
        this.ocupacao = sc.nextLine();

        System.out.print("Número de lesões cutâneas: ");
        this.numeroDeLesoesCutana = sc.nextInt();

        System.out.print("Número de nervos afetados: ");
        this.numeroDeNervosAfetados = sc.nextInt();

        System.out.print("Número de contatos registrados: ");
        this.numeroContatosRegistrados = sc.nextInt();
        sc.nextLine();

        System.out.print("Data de início do tratamento (AAAA-MM-DD): ");
        this.dataInicioTratamento = sc.nextLine();

        System.out.print("Forma clínica: ");
        this.formaClinica = Integer.valueOf(sc.nextLine());

        System.out.print("Classificação operacional: ");
        this.classificacaoOperacao = sc.nextLine().toUpperCase();

        while(true){
            try{
                System.out.print("Grau de incapacidade (ex: GRAU0, GRAU1, GRAU2): ");
                this.grauDeIncapacidadeFisicaDiagnostico = grauDeIncapacidadeFisicaDiagnostico.valueOf(sc.nextLine().toUpperCase());
                break;
            } catch (Exception e){
                System.out.println(e.getMessage());
            }
        }

        while(true){
            try{
                System.out.print("Modo de entrada (ex: CASO_NOVO, TRANSFERENCIA, RECIDIVA): ");
                this.modoDeEntrada = ModoEntrada.valueOf(sc.nextLine().toUpperCase());
                break;
            } catch(Exception e){
                System.out.println(e.getMessage());
            }
        }

        while(true){
            try{
                System.out.print("Detecção de caso novo (ex: ENCAMINHAMENTO,DEMANDA_ESPONTANEA, EXAME_COLETIVIDADE,EXAME_CONTATOS, OUTROS_MODOS, IGNORADO): ");
                this.modoDeteccaoCasoNovo = DeteccaoCasoNovo.valueOf(sc.nextLine().toUpperCase());
                break;
            } catch (Exception e){
                System.out.println(e.getMessage());
            }
        }

        while(true){
            try{
                System.out.print("Baciloscopia (ex: POSITIVA, NEGATIVA, NAO_REALIZADA, IGNORADO): ");
                this.baciloscopia = Baciloscopia.valueOf(sc.nextLine().toUpperCase());
                break;
            } catch (Exception e){
                System.out.println(e.getMessage());
            }
        }

        while(true){
            try{
                System.out.print("Esquema terapêutico inicial (ex: ADULTO, INFANTIL): ");
                this.esquemaTerapeuticoInicial = TerapeuticoInicial.valueOf(sc.nextLine().toUpperCase());
                break;
            } catch (Exception e){
                System.out.println(e.getMessage());
            }
        }



        listaNotificoes.add(this);

        System.out.println("\n=== REGISTRO CONCLUÍDO COM SUCESSO ===");

    }

}


