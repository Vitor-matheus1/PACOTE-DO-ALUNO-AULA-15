# UC12 - Aula 15: Classes, Objetos e Encapsulamento (TechStore)

Repositório contendo a resolução completa dos exercícios práticos, atividades integradoras e desafios de modelagem orientada a objetos desenvolvidos na **Unidade Curricular 12** (Turma 14330).

## 🎯 Objetivos Aplicados
* Transição da programação estruturada para a **Programação Orientada a Objetos (POO)**.
* Criação de classes e instanciação de objetos concretos.
* Aplicação de **Encapsulamento** utilizando modificadores de acesso `private` e métodos `getters` e `setters`.
* Uso de **Construtores** para inicialização segura de entidades.
* Modelagem de relacionamento entre objetos (`Pedido` associando `Cliente` e `Produto`).

## 🏗️ Arquitetura e Decisões de Modelagem
O domínio da **TechStore** foi estruturado em quatro arquivos principais:

* **`Produto.java`**: Encapsula dados do item (`nome`, `preco`, `estoque`, `categoria`) e contém regras de negócio próprias (`vender()` com validação de saldo em estoque e `reporEstoque()`).
* **`Cliente.java`**: Representa o consumidor da loja com seus dados cadastrais encapsulados (`nome`, `email`, `telefone`, `cpf`).
* **`Pedido.java`**: Realiza a composição/associação entre um `Cliente` e um `Produto`, calculando automaticamente o `valorTotal` e dando baixa no estoque apenas quando a venda é validada.
* **`Main.java`**: Classe principal responsável por instanciar os objetos, testar atualizações via setters, simular vendas e exibir os relatórios no console.

## 🚀 Como Executar
1. Clone o repositório:
   ```bash
   git clone https://github.com/Vitor-matheus1/SEU-REPOSITORIO.git
   ```
2. Compile os arquivos Java no terminal ou abra a pasta na sua IDE (VS Code / NetBeans / IntelliJ):
   ```bash
   javac *.java
   ```
3. Execute a classe principal:
   ```bash
   java Main
   ```

## 👨‍💻 Autor
**Vitor Matheus Menezes de Araújo** — Técnico em Informática (UC12 - 2026)
