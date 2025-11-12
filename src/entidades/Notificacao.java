package entidades;

import entidadeDados.DadosGerais;
import entidadeDados.DadosResidencias;
import entidadeDados.NotificacaoIndividual;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.List;

public class Notificacao {
    protected List<Notificacao> listaNotificoes;
    private DadosGerais dadosGerais;
    private DadosResidencias dadosResidencias;
    private NotificacaoIndividual notificacaoIndividual;

    public Notificacao() {
    }

    public Notificacao(List<Notificacao> listaNotificoes) {
        this.listaNotificoes = listaNotificoes;
    }

    public Notificacao(DadosGerais dadosGerais,
                       DadosResidencias dadosResidencias,
                       NotificacaoIndividual notificacaoIndividual,
                       List<Notificacao> listaNotificoes) {
        this.dadosGerais = dadosGerais;
        this.dadosResidencias = dadosResidencias;
        this.notificacaoIndividual = notificacaoIndividual;
        this.listaNotificoes = listaNotificoes;
    }

    public List<Notificacao> getListaNotificoes() {
        return listaNotificoes;
    }

    public void setListaNotificoes(List<Notificacao> listaNotificoes) {
        this.listaNotificoes = listaNotificoes;
    }

    public DadosGerais getDadosGerais() {
        return dadosGerais;
    }

    public void setDadosGerais(DadosGerais dadosGerais) {
        this.dadosGerais = dadosGerais;
    }

    public DadosResidencias getDadosResidencias() {
        return dadosResidencias;
    }

    public void setDadosResidencias(DadosResidencias dadosResidencias) {
        this.dadosResidencias = dadosResidencias;
    }

    public NotificacaoIndividual getNotificacaoIndividual() {
        return notificacaoIndividual;
    }

    public void setNotificacaoIndividual(NotificacaoIndividual notificacaoIndividual) {
        this.notificacaoIndividual = notificacaoIndividual;
    }


    public DadosGerais getGerais() {
        return dadosGerais;
    }

    public void setGerais(DadosGerais dadosGerais) {
        this.dadosGerais = dadosGerais;
    }

    public DadosResidencias getResidencias() {
        return dadosResidencias;
    }

    public void setResidencias(DadosResidencias dadosResidencias) {
        this.dadosResidencias = dadosResidencias;
    }


    public void registrarTuberculose() {}
    public void registrarMalaria() {}
    public void registrarHanseniase() {}


    public void salvarEmArquivo() {
        String caminho = "notificacoes.txt";

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(caminho, true))) {
            writer.write("=== NOTIFICAÇÃO REGISTRADA ===");
            writer.newLine();
            writer.write(toString());
            writer.newLine();
            writer.write("------------------------------");
            writer.newLine();
            System.out.println("Dados salvos no arquivo: " + caminho);
        } catch (IOException e) {
            System.out.println(" Erro ao salvar no arquivo: " + e.getMessage());
        }
    }
    @Override
    public String toString() {
        return """
                Doença: %s
                Data da Notificação: %s
                Paciente: %s
                Idade: %d
                Sexo: %s
                Município: %s
                Endereço: %s, %d - %s
                """.formatted(
                dadosGerais != null ? dadosGerais.getDoenca() : "N/A",
                dadosGerais != null ? dadosGerais.getDataDaNotificacao() : "N/A",
                notificacaoIndividual != null ? notificacaoIndividual.getNomeDoPaciente() : "N/A",
                notificacaoIndividual != null ? notificacaoIndividual.getIdade() : 0,
                notificacaoIndividual != null ? notificacaoIndividual.getSexo() : "N/A",
                dadosResidencias != null ? dadosResidencias.getMunicipioDeResidenciae() : "N/A",
                dadosResidencias != null ? dadosResidencias.getLogradouro() : "N/A",
                dadosResidencias != null ? dadosResidencias.getNumero() : 0,
                dadosResidencias != null ? dadosResidencias.getBairro() : "N/A"
        );
    }
}
