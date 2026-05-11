package templatemethod;

public abstract class PropostaCredito {

    private int numeroProposta;
    protected String nomeCliente;
    private float scoreSerasa;
    private float scoreBoaVista;

    public int getNumeroProposta() {
        return numeroProposta;
    }

    public void setNumeroProposta(int numeroProposta) {
        this.numeroProposta = numeroProposta;
    }

    public String getNomeCliente() {
        return nomeCliente;
    }

    public void setNomeCliente(String nomeCliente) {
        this.nomeCliente = nomeCliente;
    }

    public float getScoreSerasa() {
        return scoreSerasa;
    }

    public void setScoreSerasa(float scoreSerasa) {
        this.scoreSerasa = scoreSerasa;
    }

    public float getScoreBoaVista() {
        return scoreBoaVista;
    }

    public void setScoreBoaVista(float scoreBoaVista) {
        this.scoreBoaVista = scoreBoaVista;
    }

    public float calcularScoreMedio() {
        return (this.scoreSerasa + this.scoreBoaVista) / 2;
    }

    // A etapa que as classes filhas são obrigadas a implementar
    public abstract String verificarAprovacao();

    public String getTipo() {
        return "Proposta";
    }

    // O Template Method propriamente dito
    public String getInfo() {
        return getTipo() + "{" +
                "numeroProposta=" + this.numeroProposta +
                ", nomeCliente='" + this.nomeCliente + '\'' +
                ", resultado=" + this.verificarAprovacao() +
                '}';
    }
}