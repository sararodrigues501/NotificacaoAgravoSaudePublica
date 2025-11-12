import entidades.*;
import entidadeDados.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class main {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Notificacao> listaNotificacoes = new ArrayList<>();

        int opcao;
        do {
            System.out.println("\n=== MENU PRINCIPAL ===");
            System.out.println("1 - Registrar Notificação");
            System.out.println("2 - Consultar Notificação");
            System.out.println("3 - Gerar Relatório");
            System.out.println("4 - Sair");
            System.out.print("Digite a opção: ");
            opcao = scanner.nextInt();
            scanner.nextLine();

            switch (opcao) {
                case 1 -> registrarNotificacao(scanner, listaNotificacoes);
                case 2 -> consultarNotificacoes(listaNotificacoes);
                case 3 -> gerarRelatorio(listaNotificacoes);
                case 4 -> System.out.println("Saindo do programa...");
                default -> System.out.println("Opção inválida!");
            }
        } while (opcao != 4);

        scanner.close();
    }

    private static void registrarNotificacao(Scanner scanner, List<Notificacao> listaNotificacoes) {
        System.out.println("\n--- Escolha a doença ---");
        System.out.println("1 - Hanseníase");
        System.out.println("2 - Malária");
        System.out.println("3 - Tuberculose");
        System.out.print("Digite a opção: ");
        int doenca = scanner.nextInt();
        scanner.nextLine();


        DadosGerais dadosGerais = new DadosGerais();
        System.out.println("\n=== DADOS GERAIS ===");

        System.out.print("Tipo de Notificação: ");
        dadosGerais.setTipoDeNotificacao(scanner.nextLine());

        System.out.print("Doença: ");
        dadosGerais.setDoenca(getNomeDoenca(doenca));

        System.out.print("Data da Notificação (AAAA-MM-DD): ");
        dadosGerais.setDataDaNotificacao(scanner.nextLine());

        System.out.print("UF: ");
        dadosGerais.setUf(scanner.nextLine());

        System.out.print("Município de Notificação: ");
        dadosGerais.setMunicipioDeNotificacao(scanner.nextLine());

        System.out.print("Unidade de Saúde: ");
        dadosGerais.setUnidadeDeSaude(scanner.nextLine());

        System.out.print("Data de Diagnóstico (AAAA-MM-DD): ");
        dadosGerais.setDataDeDiagnostico(scanner.nextLine());


        DadosResidencias dadosResidencias = new DadosResidencias();
        System.out.println("\n=== DADOS RESIDENCIAIS ===");
        System.out.print("UF: ");
        dadosResidencias.setUf(scanner.nextLine());

        System.out.print("Município de Residência: ");
        dadosResidencias.setMunicipioDeResidenciae(scanner.nextLine());

        System.out.print("Distrito: ");
        dadosResidencias.setDistrito(scanner.nextLine());

        System.out.print("Bairro: ");
        dadosResidencias.setBairro(scanner.nextLine());

        System.out.print("Logradouro: ");
        dadosResidencias.setLogradouro(scanner.nextLine());

        System.out.print("Número: ");
        dadosResidencias.setNumero(scanner.nextInt());
        scanner.nextLine();

        System.out.print("Complemento: ");
        dadosResidencias.setComplemento(scanner.nextLine());

        System.out.print("GeoCampo1: ");
        dadosResidencias.setGeoCampo1(scanner.nextLine());

        System.out.print("GeoCampo2: ");
        dadosResidencias.setGeoCampo2(scanner.nextLine());

        System.out.print("Ponto de Referência: ");
        dadosResidencias.setPontoDeReferencia(scanner.nextLine());

        System.out.print("CEP: ");
        dadosResidencias.setCep(scanner.nextLine());

        System.out.print("Telefone: ");
        dadosResidencias.setTelefone(scanner.nextLine());

        System.out.print("Zona: ");
        dadosResidencias.setZona(scanner.nextLine());

        System.out.print("País: ");
        dadosResidencias.setPais(scanner.nextLine());


        NotificacaoIndividual notificacaoIndividual = new NotificacaoIndividual();
        System.out.println("\n=== NOTIFICAÇÃO INDIVIDUAL ===");

        System.out.print("Nome do paciente: ");
        notificacaoIndividual.setNomeDoPaciente(scanner.nextLine());

        System.out.print("Data de Nascimento (AAAA-MM-DD): ");
        notificacaoIndividual.setDataDeNascimento(scanner.nextLine());

        System.out.print("Idade: ");
        notificacaoIndividual.setIdade(scanner.nextInt());
        scanner.nextLine();

        System.out.print("Sexo (M/F): ");
        notificacaoIndividual.setSexo(scanner.nextLine());

        System.out.print("Gestante: ");
        notificacaoIndividual.setGestante(scanner.nextLine());

        System.out.print("Raça/Cor: ");
        notificacaoIndividual.setRaca(scanner.nextLine());

        System.out.print("Escolaridade: ");
        notificacaoIndividual.setEscolaridade(scanner.nextLine());

        System.out.print("Cartão do SUS: ");
        notificacaoIndividual.setCartaoDoSUS(scanner.nextLine());

        System.out.print("Nome da Mãe: ");
        notificacaoIndividual.setNomeDaMae(scanner.nextLine());


        switch (doenca) {
            case 1 -> {
                NotificacaoHanseniase n = new NotificacaoHanseniase(listaNotificacoes);
                n.setGerais(dadosGerais);
                n.setResidencias(dadosResidencias);
                n.setNotificacaoIndividual(notificacaoIndividual);
                n.registrarHanseniase();
                n.salvarEmArquivo();
            }
            case 2 -> {
                NotificacaoMalaria n = new NotificacaoMalaria(listaNotificacoes);
                n.setGerais(dadosGerais);
                n.setResidencias(dadosResidencias);
                n.setNotificacaoIndividual(notificacaoIndividual);
                n.registrarMalaria();
                n.salvarEmArquivo();
            }
            case 3 -> {
                NotificacaoTuberculose n = new NotificacaoTuberculose(listaNotificacoes);
                n.setGerais(dadosGerais);
                n.setResidencias(dadosResidencias);
                n.setNotificacaoIndividual(notificacaoIndividual);
                n.registrarTuberculose();
                n.salvarEmArquivo();
            }
            default -> System.out.println("Opção inválida!");
        }
    }

    private static void consultarNotificacoes(List<Notificacao> listaNotificacoes) {
        System.out.println("\n=== CONSULTA DE NOTIFICAÇÕES ===");
        if (listaNotificacoes.isEmpty()) {
            System.out.println("Nenhuma notificação registrada.");
        } else {
            for (Notificacao n : listaNotificacoes) {
                System.out.println("\n--- " + n.getClass().getSimpleName() + " ---");
                DadosGerais g = n.getGerais();
                DadosResidencias r = n.getResidencias();
                NotificacaoIndividual p = n.getNotificacaoIndividual();

                System.out.println("Doença: " + g.getDoenca());
                System.out.println("Data Notificação: " + g.getDataDaNotificacao());
                System.out.println("Unidade de Saúde: " + g.getUnidadeDeSaude());
                System.out.println("Endereço: " + r.getLogradouro() + ", " + r.getNumero() + ", " + r.getBairro());
                System.out.println("Paciente: " + p.getNomeDoPaciente() + ", Idade: " + p.getIdade() + ", Sexo: " + p.getSexo());
            }
        }
    }

    private static void gerarRelatorio(List<Notificacao> listaNotificacoes) {

        System.out.println("\n=== RELATÓRIO ===");
        long hanseniaseCount = listaNotificacoes.stream().filter(n -> n instanceof NotificacaoHanseniase).count();
        long malariaCount = listaNotificacoes.stream().filter(n -> n instanceof NotificacaoMalaria).count();
        long tuberculoseCount = listaNotificacoes.stream().filter(n -> n instanceof NotificacaoTuberculose).count();

        System.out.println("Total de notificações: " + listaNotificacoes.size());
        System.out.println("Hanseníase: " + hanseniaseCount);
        System.out.println("Malária: " + malariaCount);
        System.out.println("Tuberculose: " + tuberculoseCount);
    }
    private static String getNomeDoenca(int opcao) {
        return switch (opcao) {
            case 1 -> "Hanseníase";
            case 2 -> "Malária";
            case 3 -> "Tuberculose";
            default -> "Desconhecida";
        };
    }
}
