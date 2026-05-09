package padroescriacao.builder;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class PassageiroBuilderTest {

    @Test
    void deveRetornarExcecaoParaPassageiroSemNumeroBilhete() {
        try {
            PassageiroBuilder passageiroBuilder = new PassageiroBuilder();
            Passageiro passageiro = passageiroBuilder
                    .setNome("Vitorio")
                    .setEmail("vitorio@email.com")
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Número do bilhete inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarExcecaoParaPassageiroSemNome() {
        try {
            PassageiroBuilder passageiroBuilder = new PassageiroBuilder();
            Passageiro passageiro = passageiroBuilder
                    .setNumeroBilhete(12345)
                    .setEmail("vitorio@email.com")
                    .build();
            fail();
        } catch (IllegalArgumentException e) {
            assertEquals("Nome inválido", e.getMessage());
        }
    }

    @Test
    void deveRetornarPassageiroValido() {
        PassageiroBuilder passageiroBuilder = new PassageiroBuilder();
        Passageiro passageiro = passageiroBuilder
                .setNumeroBilhete(12345)
                .setNome("Vitorio")
                .setEmail("vitorio@email.com")
                .setOrigem("GIG")
                .setDestino("JFK")
                .setVoo("AA987")
                .setAssento("12A")
                .build();

        assertNotNull(passageiro);
        assertEquals(12345, passageiro.getNumeroBilhete());
        assertEquals("Vitorio", passageiro.getNome());
        assertEquals("vitorio@email.com", passageiro.getEmail());
        assertEquals("GIG", passageiro.getOrigem());
        assertEquals("JFK", passageiro.getDestino());
        assertEquals("AA987", passageiro.getVoo());
        assertEquals("12A", passageiro.getAssento());
    }
}
