package entidadeDados;

public class NotificacaoIndividual {
    private String nomeDoPaciente;
    private String dataDeNascimento;
    private Integer idade;
    private String sexo;
    private String gestante;
    private String raca;
    private String escolaridade;
    private String cartaoDoSUS;
    private String nomeDaMae;

    public NotificacaoIndividual() {
    }

    public String getNomeDoPaciente(String nomeDoPaciente,
                                    String dataDeNascimento,
                                    Integer idade,
                                    String sexo,
                                    String gestante,
                                    String raca,
                                    String escolaridade,
                                    String cartaoDoSUS,
                                    String nomeDaMae) {

        this.nomeDoPaciente = nomeDoPaciente;
        this.dataDeNascimento = dataDeNascimento;
        this.idade = idade;
        this.sexo = sexo;
        this.gestante = gestante;
        this.raca = raca;
        this.escolaridade = escolaridade;
        this.cartaoDoSUS = cartaoDoSUS;
        this.nomeDaMae = nomeDaMae;
        return nomeDoPaciente;
    }

    public String getNomeDoPaciente() {
        return nomeDoPaciente;
    }

    public void setNomeDoPaciente(String nomeDoPaciente) {
        this.nomeDoPaciente = nomeDoPaciente;
    }

    public String getDataDeNascimento() {
        return dataDeNascimento;
    }

    public void setDataDeNascimento(String dataDeNascimento) {
        this.dataDeNascimento = dataDeNascimento;
    }

    public Integer getIdade() {
        return idade;
    }

    public void setIdade(Integer idade) {
        this.idade = idade;
    }

    public String getSexo() {
        return sexo;
    }

    public void setSexo(String sexo) {
        this.sexo = sexo;
    }

    public String getGestante() {
        return gestante;
    }

    public void setGestante(String gestante) {
        this.gestante = gestante;
    }

    public String getRaca() {
        return raca;
    }

    public void setRaca(String raca) {
        this.raca = raca;
    }

    public String getEscolaridade() {
        return escolaridade;
    }

    public void setEscolaridade(String escolaridade) {
        this.escolaridade = escolaridade;
    }

    public String getCartaoDoSUS() {
        return cartaoDoSUS;
    }

    public void setCartaoDoSUS(String cartaoDoSUS) {
        this.cartaoDoSUS = cartaoDoSUS;
    }

    public String getNomeDaMae() {
        return nomeDaMae;
    }

    public void setNomeDaMae(String nomeDaMae) {
        this.nomeDaMae = nomeDaMae;
    }
}