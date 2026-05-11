package templatemethod;

public class PropostaFinanciamentoVeiculo extends PropostaCredito {

    public String verificarAprovacao() {
        if (this.calcularScoreMedio() >= 700.0f) {
            return "Aprovada";
        } else {
            return "Reprovada";
        }
    }

    @Override
    public String getTipo() {
        return "PropostaFinanciamento";
    }
}