# Projeto Aeroporto - Padrão de Projeto Builder

Este projeto demonstra a aplicação do padrão de projeto **Builder** no contexto de um sistema de aeroporto, mais especificamente na construção de passageiros/passagens aéreas (`Passageiro`).

## Descrição

O padrão Builder é utilizado para construir objetos complexos passo a passo. No caso de um passageiro de avião, existem dezenas de atributos opcionais e obrigatórios (como nome, bilhete, assento, voo, portão de embarque, etc). Em vez de usar construtores gigantes ou múltiplos construtores (telescoping constructor), o Builder permite instanciar o objeto de forma limpa e fluida.

Neste projeto foram criadas:
- A classe `Passageiro`, que armazena todas as informações da viagem e do indivíduo.
- A classe `PassageiroBuilder`, que encapsula a lógica de construção e valida as informações essenciais (como número do bilhete e nome) antes de retornar o objeto final.

## Diagrama de Classes

O diagrama abaixo ilustra a relação entre `PassageiroBuilder` e `Passageiro`.

![Diagrama de Classes](diagrama.png)

## Casos de Teste (JUnit 5)

Os testes automatizados garantem que as regras de negócio de construção da classe funcionem adequadamente:
1. `deveRetornarExcecaoParaPassageiroSemNumeroBilhete`: Garante que não seja possível criar um passageiro sem informar o número do bilhete (Lança `IllegalArgumentException`).
2. `deveRetornarExcecaoParaPassageiroSemNome`: Garante que não seja possível criar um passageiro sem informar o nome (Lança `IllegalArgumentException`).
3. `deveRetornarPassageiroValido`: Criação de um passageiro passando os atributos corretamente.

## Estrutura do Projeto

O projeto é estruturado em Maven. Você pode importá-lo em sua IDE favorita (IntelliJ, Eclipse) e rodar os testes via JUnit:
- `src/main/java/padroescriacao/builder/Passageiro.java`
- `src/main/java/padroescriacao/builder/PassageiroBuilder.java`
- `src/test/java/padroescriacao/builder/PassageiroBuilderTest.java`

**Nota:** Os testes e as classes foram baseados no escopo do projeto de Aluno/AlunoBuilder, refatorados para a realidade de aeroporto (Passageiro).
