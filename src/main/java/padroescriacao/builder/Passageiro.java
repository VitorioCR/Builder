package padroescriacao.builder;

import java.util.Date;

public class Passageiro {

    private int numeroBilhete;
    private String nome;
    private Date dataNascimento;
    private String passaporte;
    private String cpf;
    private String nacionalidade;
    private String origem;
    private String destino;
    private String voo;
    private String assento;
    private String classe;
    private String portaoEmbarque;
    private String horaEmbarque;
    private int bagagensDespachadas;
    private String email;
    private String celular;

    public Passageiro() {
        this.numeroBilhete = 0;
        this.nome = "";
    }

    public int getNumeroBilhete() {
        return numeroBilhete;
    }

    public void setNumeroBilhete(int numeroBilhete) {
        this.numeroBilhete = numeroBilhete;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Date getDataNascimento() {
        return dataNascimento;
    }

    public void setDataNascimento(Date dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public String getPassaporte() {
        return passaporte;
    }

    public void setPassaporte(String passaporte) {
        this.passaporte = passaporte;
    }

    public String getCpf() {
        return cpf;
    }

    public void setCpf(String cpf) {
        this.cpf = cpf;
    }

    public String getNacionalidade() {
        return nacionalidade;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public String getOrigem() {
        return origem;
    }

    public void setOrigem(String origem) {
        this.origem = origem;
    }

    public String getDestino() {
        return destino;
    }

    public void setDestino(String destino) {
        this.destino = destino;
    }

    public String getVoo() {
        return voo;
    }

    public void setVoo(String voo) {
        this.voo = voo;
    }

    public String getAssento() {
        return assento;
    }

    public void setAssento(String assento) {
        this.assento = assento;
    }

    public String getClasse() {
        return classe;
    }

    public void setClasse(String classe) {
        this.classe = classe;
    }

    public String getPortaoEmbarque() {
        return portaoEmbarque;
    }

    public void setPortaoEmbarque(String portaoEmbarque) {
        this.portaoEmbarque = portaoEmbarque;
    }

    public String getHoraEmbarque() {
        return horaEmbarque;
    }

    public void setHoraEmbarque(String horaEmbarque) {
        this.horaEmbarque = horaEmbarque;
    }

    public int getBagagensDespachadas() {
        return bagagensDespachadas;
    }

    public void setBagagensDespachadas(int bagagensDespachadas) {
        this.bagagensDespachadas = bagagensDespachadas;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getCelular() {
        return celular;
    }

    public void setCelular(String celular) {
        this.celular = celular;
    }
}
