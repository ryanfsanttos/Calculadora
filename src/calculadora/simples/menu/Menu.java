package calculadora.simples.menu;

import calculadora.simples.domain.Calculadora;
import calculadora.simples.domain.Operacao;
import calculadora.simples.result.Resultado;

import java.util.Scanner;

    public class Menu {
            private final Scanner leitura = new Scanner(System.in);
            private final Calculadora calculadora = new Calculadora();

            public void executar() {
                int opcao;

                do {
                    mostrarMenu();
                    opcao = leitura.nextInt();

                    Resultado resultado = null;

                    switch (opcao) {
                        case 1:
                            System.out.println("Opção selecionada -> Adição");
                            resultado = calculadora.somar(lerOperacaoBinaria('+'));
                            break;

                        case 2:
                            System.out.println("Opção selecionada -> Subtração");
                            resultado = calculadora.subtrair(lerOperacaoBinaria('-'));
                            break;

                        case 3:
                            System.out.println("Opção selecionada -> Multiplicação");
                            resultado = calculadora.multiplicar(lerOperacaoBinaria('*'));
                            break;

                        case 4:
                            System.out.println("Opção selecionada -> Divisão");
                            resultado = calculadora.dividir(lerOperacaoBinaria('/'));
                            break;

                        case 5:
                            System.out.println("Opção selecionada -> Potenciação");
                            resultado = calculadora.potencia(lerOperacaoBinaria('^'));
                            break;

                        case 6:
                            System.out.println("Opção selecionada -> Raiz Quadrada");
                            resultado = calculadora.raizQuadrada(lerOperacaoUnaria('√'));
                            break;

                        case 0:
                            System.out.println("Encerrando...");
                            break;

                        default:
                            System.out.println("Opção inválida.");
                            break;
                    }

                    if (resultado != null) {
                        System.out.println(resultado);
                    }

                    System.out.println();

                } while (opcao != 0);

                leitura.close();
            }

            private void mostrarMenu() {
                System.out.println("============================================");
                System.out.println("                CALCULADORA               ");
                System.out.println("============================================");
                System.out.println("1 - Adição");
                System.out.println("2 - Subtração");
                System.out.println("3 - Multiplicação");
                System.out.println("4 - Divisão");
                System.out.println("5 - Potenciação");
                System.out.println("6 - Raiz Quadrada");
                System.out.println("0 - Sair");
                System.out.print("Escolha uma opção: ");
            }

            private Operacao lerOperacaoBinaria(char simbolo) {
                System.out.print("Digite o primeiro valor: ");
                double num1 = leitura.nextDouble();

                System.out.print("Digite o segundo valor: ");
                double num2 = leitura.nextDouble();

                return new Operacao(num1, num2, simbolo);
            }

            private Operacao lerOperacaoUnaria(char simbolo) {
                System.out.print("Digite o valor: ");
                double num1 = leitura.nextDouble();

                return new Operacao(num1, 0, simbolo);
            }
    }
