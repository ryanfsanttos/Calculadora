package calculadora.simples.domain;


import calculadora.simples.result.Resultado;

public class Calculadora {

    public Resultado somar(Operacao operacao) {
        double valor = operacao.getNum1() + operacao.getNum2();
        return Resultado.sucesso(valor);
    }

    public Resultado subtrair(Operacao operacao) {
        double valor = operacao.getNum1() - operacao.getNum2();
        return Resultado.sucesso(valor);
    }

    public Resultado multiplicar(Operacao operacao) {
        double valor = operacao.getNum1() * operacao.getNum2();
        return Resultado.sucesso(valor);
    }

    public Resultado dividir(Operacao operacao) {
        if (operacao.getNum2() == 0) {
            return Resultado.erro("Não é possível dividir por zero.");
        }

        double valor = operacao.getNum1() / operacao.getNum2();
        return Resultado.sucesso(valor);
    }

    public Resultado potencia(Operacao operacao) {
        double valor = Math.pow(operacao.getNum1(), operacao.getNum2());

        if (Double.isInfinite(valor) || Double.isNaN(valor)) {
            return Resultado.erro("Resultado muito grande ou inválido.");
        }

        return Resultado.sucesso(valor);
    }

    public Resultado raizQuadrada(Operacao operacao) {
        if (operacao.getNum1() < 0) {
            return Resultado.erro("Não existe raiz quadrada de número negativo.");
        }

        double valor = Math.sqrt(operacao.getNum1());
        return Resultado.sucesso(valor);
    }
}