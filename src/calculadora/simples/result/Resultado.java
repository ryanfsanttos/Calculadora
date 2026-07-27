package calculadora.simples.result;

public class Resultado {
    private boolean sucesso;
    private double valor;
    private String mensagem;

    private Resultado(boolean sucesso, double valor, String mensagem) {
        this.sucesso = sucesso;
        this.valor = valor;
        this.mensagem = mensagem;
    }

    public static Resultado sucesso(double valor) {
        return new Resultado(true, valor, null);
    }

    public static Resultado erro(String mensagem) {
        return new Resultado(false, Double.NaN, mensagem);
    }

    public boolean inSucesso() {
        return sucesso;
    }

    public double getValor() {
        return valor;
    }

    public String getMensagem() {
        return mensagem;
    }

    public String toString() {
        return sucesso ? "O resultado é: " + valor : mensagem;
    }

}
