## 🏦 BankExercise - Sistema de Simulação Bancária

Este projeto é um exercício prático desenvolvido em Java para consolidar fundamentos de Programação Orientada a Objetos (POO). 
Ele simula o fluxo básico de um sistema bancário, desde a abertura de conta até operações financeiras cotidianas.

## 💻 Sobre o Projeto

O objetivo principal foi aplicar conceitos de encapsulamento e lógica de negócios em um ambiente controlado. O sistema permite que um usuário abra uma conta, realize depósitos, saques (com taxa administrativa) e altere o nome do titular.
Principais Funcionalidades:

Cadastro de Conta: Abertura com número de conta (imutável) e nome do titular.

Depósito Inicial Opcional: Suporte a diferentes fluxos de criação de conta usando sobrecarga de construtores.

Gestão de Saldo: Operações de depósito e saque com atualização em tempo real.

Taxa de Saque: Implementação de regra de negócio que aplica uma taxa fixa de R$ 5,00 a cada operação de saque.

Encapsulamento Estrito: Proteção dos dados financeiros, permitindo alteração de saldo apenas via métodos específicos.

## 🛠️ Tecnologias Utilizadas

Linguagem: Java (JDK 17+)

Paradigma: Programação Orientada a Objetos (POO)

Entrada de Dados: Scanner API

## 🎓 Conceitos de POO Aplicados

Durante o desenvolvimento, foquei em aplicar as melhores práticas de Java:

Encapsulamento: Uso de modificadores de acesso private para proteger o saldo e o número da conta, expondo apenas o necessário via getters e setters.

Construtores: Implementação de múltiplos construtores para lidar com diferentes cenários de entrada de dados. 

Palavra-chave this: Utilizada para diferenciar atributos de classe de parâmetros locais.
    
Lógica de Formatação: Tratamento de dados para exibição amigável no console.

## 🚀 Como Executar
   Clone o repositório:
    
    bash git clone https://github.com/MidiaGC/BankExercise.git

Navegue até a pasta do projeto e compile os arquivos:
Bash

    javac Program.java

Execute a aplicação:
Bash

    java Program

Desenvolvido por Guilherme Canuto LinkedIn: guilhermecanuto
