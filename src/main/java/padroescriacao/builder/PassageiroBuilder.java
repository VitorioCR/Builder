package padroescriacao.builder;

import java.util.Date;

public class PassageiroBuilder {

    private Passageiro passageiro;

    public PassageiroBuilder() {
        passageiro = new Passageiro();
    }

    public Passageiro build() {
        if (passageiro.getNumeroBilhete() == 0) {
            throw new IllegalArgumentException("Número do bilhete inválido");
        }
        if (passageiro.getNome().equals("")) {
            throw new IllegalArgumentException("Nome inválido");
        }
        return passageiro;
    }

    public PassageiroBuilder setNumeroBilhete(int numeroBilhete) {
        passageiro.setNumeroBilhete(numeroBilhete);
        return this;
    }

    public PassageiroBuilder setNome(String nome) {
        passageiro.setNome(nome);
        return this;
    }

    public PassageiroBuilder setDataNascimento(Date dataNascimento) {
        passageiro.setDataNascimento(dataNascimento);
        return this;
    }

    public PassageiroBuilder setPassaporte(String passaporte) {
        passageiro.setPassaporte(passaporte);
        return this;
    }

    public PassageiroBuilder setCpf(String cpf) {
        passageiro.setCpf(cpf);
        return this;
    }

    public PassageiroBuilder setNacionalidade(String nacionalidade) {
        passageiro.setNacionalidade(nacionalidade);
        return this;
    }

    public PassageiroBuilder setOrigem(String origem) {
        passageiro.setOrigem(origem);
        return this;
    }

    public PassageiroBuilder setDestino(String destino) {
        passageiro.setDestino(destino);
        return this;
    }

    public PassageiroBuilder setVoo(String voo) {
        passageiro.setVoo(voo);
        return this;
    }

    public PassageiroBuilder setAssento(String assento) {
        passageiro.setAssento(assento);
        return this;
    }

    public PassageiroBuilder setClasse(String classe) {
        passageiro.setClasse(classe);
        return this;
    }

    public PassageiroBuilder setPortaoEmbarque(String portaoEmbarque) {
        passageiro.setPortaoEmbarque(portaoEmbarque);
        return this;
    }

    public PassageiroBuilder setHoraEmbarque(String horaEmbarque) {
        passageiro.setHoraEmbarque(horaEmbarque);
        return this;
    }

    public PassageiroBuilder setBagagensDespachadas(int bagagensDespachadas) {
        passageiro.setBagagensDespachadas(bagagensDespachadas);
        return this;
    }

    public PassageiroBuilder setEmail(String email) {
        passageiro.setEmail(email);
        return this;
    }

    public PassageiroBuilder setCelular(String celular) {
        passageiro.setCelular(celular);
        return this;
    }

}
