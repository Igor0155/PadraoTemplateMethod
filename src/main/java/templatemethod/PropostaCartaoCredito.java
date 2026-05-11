package templatemethod;

public class PropostaCartaoCredito extends PropostaCredito {

    public String verificarAprovacao() {
        if (this.calcularScoreMedio() >= 600.0f) {
            return "Aprovada";
        } else {
            return "Reprovada";
        }
    }

}