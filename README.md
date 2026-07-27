# 🧮 Calculadora em Java

Projeto de uma calculadora desenvolvida em **Java** utilizando os princípios da **Programação Orientada a Objetos (POO)**.

## 📖 Sobre o projeto

Este projeto foi criado para praticar conceitos fundamentais da linguagem Java, como:

- Programação Orientada a Objetos (POO)
- Classes e Objetos
- Encapsulamento
- Métodos
- Organização em pacotes
- Entrada de dados com `Scanner`
- Estrutura de decisão (`switch`)
- Operações matemáticas

A aplicação é executada pelo terminal, onde o usuário escolhe uma operação matemática, informa os valores desejados e recebe o resultado.

---

## ✨ Funcionalidades

- ➕ Adição
- ➖ Subtração
- ✖️ Multiplicação
- ➗ Divisão
- 🔼 Potenciação
- √ Raiz Quadrada
- 🚪 Encerramento da aplicação

---

## 📂 Estrutura do projeto

```text
src/
└── calculadora.simples
    ├── Main.java
    │
    ├── domain
    │   ├── Calculadora.java
    │   └── Operacao.java
    │
    ├── menu
    │   └── Menu.java
    │
    └── result
        └── Resultado.java
```

---

## 📌 Responsabilidade de cada classe

### `Main.java`

Responsável por iniciar a aplicação.

---

### `Calculadora.java`

Contém toda a lógica matemática da aplicação.

Operações implementadas:

- Somar
- Subtrair
- Multiplicar
- Dividir
- Potenciação
- Raiz Quadrada

---

### `Operacao.java`

Classe responsável por armazenar os dados da operação realizada pelo usuário.

Exemplos:

- Primeiro número
- Segundo número
- Tipo da operação

---

### `Menu.java`

Responsável pela interação com o usuário.

Funções:

- Exibir o menu
- Ler a opção escolhida
- Solicitar os números
- Chamar a calculadora
- Exibir o resultado

---

### `Resultado.java`

Responsável por apresentar o resultado da operação realizada e, quando necessário, mensagens de erro ou validação.

---

## 🚀 Como executar

1. Clone o repositório:

```bash
git clone https://github.com/ryanfsanttos/Calculadora.git
```

2. Abra o projeto no **IntelliJ IDEA**

3. Execute a classe:

```text
Main.java
```

---

## 💻 Exemplo de execução

```text
============================================
               CALCULADORA
============================================

1 - Adição
2 - Subtração
3 - Multiplicação
4 - Divisão
5 - Potenciação
6 - Raiz Quadrada
0 - Sair

Escolha uma opção:
```

---

## 🛠️ Tecnologias utilizadas

- Java
- IntelliJ IDEA
- Git
- GitHub

---

## 🎯 Objetivo

Desenvolver uma aplicação simples para reforçar os conceitos de Programação Orientada a Objetos, organização em pacotes e boas práticas de desenvolvimento em Java.

---

## 👨‍💻 Autor

**Ryan Santos - "Santtos"**

Desenvolvedor em formação, apaixonado por tecnologia e desenvolvimento back-end com Java.
