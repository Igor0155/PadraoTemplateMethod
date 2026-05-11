package templatemethod;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PropostaFinanciamentoVeiculoTest {

    @Test
    void deveRetornarAprovada() {
        PropostaFinanciamentoVeiculo proposta = new PropostaFinanciamentoVeiculo();
        proposta.setScoreSerasa(700.0f);
        proposta.setScoreBoaVista(700.0f);
        assertEquals("Aprovada", proposta.verificarAprovacao());
    }

    @Test
    void deveRetornarReprovada() {
        PropostaFinanciamentoVeiculo proposta = new PropostaFinanciamentoVeiculo();
        proposta.setScoreSerasa(700.0f);
        proposta.setScoreBoaVista(699.0f);
        assertEquals("Reprovada", proposta.verificarAprovacao());
    }

    @Test
    void deveRetornarInformacoes() {
        PropostaFinanciamentoVeiculo proposta = new PropostaFinanciamentoVeiculo();
        proposta.setScoreSerasa(700.0f);
        proposta.setScoreBoaVista(700.0f);
        proposta.setNomeCliente("Marco Oliveira");
        proposta.setNumeroProposta(1001);
        assertEquals("PropostaFinanciamento{numeroProposta=1001, nomeCliente='Marco Oliveira', resultado=Aprovada}",
                proposta.getInfo());
    }
}