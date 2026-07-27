package calculadora.simples.domain;

public class Operacao {
    private double num1;
    private double num2;
    private char simbolo;

    public Operacao() {
    }

    public Operacao(double num1, double num2, char simbolo) {
        this.num1 = num1;
        this.num2 = num2;
        this.simbolo = simbolo;
    }

    public double getNum1 () {
        return num1;
    }

    public void setNum1(double num1) {
        this.num1 = num1;
    }

    public double getNum2() {
        return num2;
    }

    public void setNum2() {
        this.num2 = num2;
    }

    public char getSimbolo() {
        return simbolo;
    }

    public void setSimbolo() {
        this.simbolo = simbolo;
    }
}
