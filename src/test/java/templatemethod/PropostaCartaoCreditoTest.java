package templatemethod;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PropostaCartaoCreditoTest {

    @Test
    void deveRetornarAprovada() {
        PropostaCartaoCredito proposta = new PropostaCartaoCredito();
        proposta.setScoreSerasa(600.0f);
        proposta.setScoreBoaVista(600.0f);
        assertEquals("Aprovada", proposta.verificarAprovacao());
    }

    @Test
    void deveRetornarReprovada() {
        PropostaCartaoCredito proposta = new PropostaCartaoCredito();
        proposta.setScoreSerasa(600.0f);
        proposta.setScoreBoaVista(599.0f);
        assertEquals("Reprovada", proposta.verificarAprovacao());
    }

    @Test
    void deveRetornarInformacoes() {
        PropostaCartaoCredito proposta = new PropostaCartaoCredito();
        proposta.setScoreSerasa(600.0f);
        proposta.setScoreBoaVista(599.0f);
        proposta.setNomeCliente("Marcelo Silva");
        proposta.setNumeroProposta(1002);
        assertEquals("Proposta{numeroProposta=1002, nomeCliente='Marcelo Silva', resultado=Reprovada}",
                proposta.getInfo());
    }
}