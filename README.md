# Padrão de Projeto Visitor

Projeto desenvolvido para a disciplina de **Arquitetura e Projeto de Software**.

Este projeto demonstra a implementação do padrão comportamental **Visitor**, que tem como objetivo representar uma operação a ser executada nos elementos de uma estrutura de objetos, permitindo definir uma nova operação sem mudar as classes dos elementos sobre os quais ela opera.

O padrão foi aplicado para modelar a **exibição de itens de estoque**. O `EstoqueVisitor` visita cada tipo de item (`Perecivel`, `NaoPerecivel`, `Refrigerado`) e exibe suas informações específicas sem modificar as classes dos itens.

## Diagrama de Classes:

<img width="3014" height="2045" alt="Image" src="https://github.com/user-attachments/assets/a8edb0a2-8ba7-43f2-98e3-a2a57c1b6f60" />

## Estrutura

| Classe | Papel |
|---|---|
| `ItemEstoque` | Interface dos elementos — declara `aceitar(Visitor)` |
| `Perecivel` | Elemento concreto — item com data de validade |
| `NaoPerecivel` | Elemento concreto — item com quantidade em estoque |
| `Refrigerado` | Elemento concreto — item com temperatura máxima |
| `Visitor` | Interface do visitante |
| `EstoqueVisitor` | Visitante concreto — exibe cada tipo de item |

## Funcionamento

Cada elemento implementa `aceitar(Visitor)`, que chama o método específico do visitor para aquele tipo. O `EstoqueVisitor` tem um método diferente para cada tipo de item:

- `Perecivel.aceitar(visitor)` → `visitor.exibirPerecivel(this)`
- `NaoPerecivel.aceitar(visitor)` → `visitor.exibirNaoPerecivel(this)`
- `Refrigerado.aceitar(visitor)` → `visitor.exibirRefrigerado(this)`

Isso evita estruturas como:
- `if (item instanceof Perecivel) exibirPerecivel()`
- `else if (item instanceof NaoPerecivel) exibirNaoPerecivel()`

## Vantagens

- Adiciona operações a objetos sem modificar suas classes
- Centraliza operações relacionadas num único visitante
- Facilita a adição de novos visitantes com novas operações
- Segue o princípio Aberto/Fechado (Open/Closed Principle)

## Como executar

Abrir o projeto no IntelliJ como um projeto Maven e executar os testes localizados em:

- `EstoqueVisitorTest`
