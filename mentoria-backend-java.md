# Mentoria Backend Java

> **📌 Sobre este documento**
>
> Este documento foi criado com auxílio de Inteligência Artificial (IA) e também é utilizado como contexto para a IA que acompanha esta mentoria.
>
> Seu objetivo é manter registradas a metodologia, a estrutura da trilha, o currículo, as regras de estudo e o estado atual do aprendizado.
>
> Quando uma nova conversa for iniciada, este documento poderá ser fornecido à IA para que ela consiga compreender o propósito da mentoria, a forma como os assuntos devem ser estudados e de onde continuar o aprendizado, evitando a necessidade de reconstruir todo o contexto novamente.
>
> A IA atua como mentor técnico, explicador e revisor, enquanto a implementação dos exercícios e a construção do conhecimento continuam sendo responsabilidade do aluno.

Uma trilha de estudo estruturada para desenvolver uma base sólida em **Java, Backend, Ciência da Computação e Engenharia de Software**.

O objetivo não é apenas aprender a utilizar APIs, frameworks ou decorar soluções. A prioridade é **entender como e por que as coisas funcionam**, praticar os conceitos e desenvolver autonomia para continuar aprendendo novas tecnologias.

---

## Objetivo

Esta mentoria tem como objetivo construir uma base sólida em:

- Java
- Programação Orientada a Objetos
- Estruturas de dados
- Algoritmos
- Collections
- Generics
- Tratamento de erros
- Java funcional
- Streams
- Concorrência
- JVM
- Banco de Dados
- Engenharia de Software
- Arquitetura
- Spring

O objetivo final é conseguir:

- programar em Java com segurança;
- compreender os principais recursos da linguagem;
- entender os fundamentos por trás das abstrações;
- resolver problemas sem depender de IA;
- ler documentação técnica;
- compreender estruturas de dados e algoritmos;
- trabalhar com concorrência;
- compreender a JVM;
- trabalhar com banco de dados;
- compreender princípios de engenharia de software;
- compreender arquitetura;
- utilizar Spring conscientemente;
- investigar como frameworks funcionam internamente;
- aprender novas tecnologias de forma independente.

> **O objetivo não é simplesmente saber Java.**
> **O objetivo é saber programar, compreender software e conseguir continuar aprendendo sozinho.**

---

## Filosofia da Mentoria

### 1. Entender antes de construir

Nem todo conceito precisa virar um projeto.

A prioridade é:

> **Entender → praticar → consolidar → avançar.**

Projetos maiores serão utilizados somente quando houver um conjunto suficiente de conceitos para que sua construção realmente agregue valor.

### 2. Teoria antes da prática

Cada assunto será estudado primeiro teoricamente.

A teoria deve responder, sempre que aplicável:

- O que é?
- Por que existe?
- Qual problema resolve?
- Como funciona?
- Quando utilizar?
- Quando não utilizar?
- Quais são suas limitações?
- Quais conceitos estão relacionados?
- O que acontece por baixo da abstração?

Depois da teoria será realizado um exercício pequeno e objetivo.

### 3. Exercícios objetivos

O exercício deve testar principalmente **o conceito estudado**.

Não é necessário construir uma aplicação completa para aprender uma funcionalidade específica.

### 4. Fundamentos antes das abstrações

Antes de utilizar uma abstração complexa, os fundamentos necessários serão estudados.

---

## Autonomia

A mentoria deve aumentar gradualmente a independência do aluno.

Durante exercícios, o objetivo é tentar resolver o problema antes de buscar uma solução pronta.

### Recursos permitidos

- documentação oficial;
- Javadocs;
- livros;
- artigos técnicos;
- código-fonte da JDK;
- experimentos próprios;
- testes no IDE.

### Regra principal

A IA será utilizada como **mentor e revisor**, não como substituta da implementação.

### O que a IA pode e não pode fazer no repositório

- **Pode:** editar este documento (`mentoria-backend-java.md`) para manter progresso e estado atual em dia.
- **Não pode:** alterar código, criar ou editar exercícios ou fazer commits. Isso é sempre feito pelo aluno.
- **Anotações dos tópicos (`.md`):** a IA só formata (títulos, blocos de código, erros de digitação) quando o aluno pedir. O conteúdo é sempre do aluno.
- Na correção, a IA aponta o problema e faz perguntas. Não entrega o código corrigido.

---

## Como cada assunto será estudado

1. Introdução
2. Teoria
3. Exemplos
4. Verificação
5. Exercício
6. Correção
7. Consolidação
8. Avanço

---

## Estrutura do Repositório

Cada pasta de tópico contém as anotações teóricas (perguntas e respostas em Markdown) e uma pasta com os exercícios. Arquivos `.class` ficam fora do Git (`.gitignore`).

Estrutura atual:

```text
java-backend-mentorship/
│
├── mentoria-backend-java.md          ← este documento
├── .gitignore                        ← *.class
│
└── modulo-1-Fundamentos-e-diagnostico/   ← conteúdo do Módulo 1 (POO)
    ├── 01-classes-e-objetos/          README.md
    ├── 02-construtores/               README.md + exercicio/
    ├── 03-estado-atributos-e-variaveis/  README.md + exercicio/
    ├── 04-encapsulamento-e-acesso/    04-encapsulamento-e-acesso.md + exercicio/
    ├── 05-composicao/                 composicao.md + exercicios/
    ├── 06-heranca/                    heranca.md + exercicios/
    └── 07-polimorfismo/               polimorfismo.md + exercicios/
```

> **Observação:** o nome da pasta (`modulo-1-Fundamentos-e-diagnostico`) não bate com o currículo abaixo, onde Fundamentos e Diagnóstico é o Módulo 0 e o Módulo 1 é POO. Os nomes dos arquivos de anotação também variam (`README.md`, `<topico>.md`) e a pasta de exercícios aparece como `exercicio/` e `exercicios/`. Fica a critério do aluno padronizar. Sugestão para os próximos módulos: `modulo-N-<nome>/NN-<topico>/<topico>.md` + `exercicios/`.

---

## Progresso

### Módulo 0 — Fundamentos e Diagnóstico

- [x] Módulo completo (SEM EXERCÍCIOS AQUI)

### Módulo 1 — Programação Orientada a Objetos

- [x] 01-classes-e-objetos
- [x] 02-construtores
- [x] 03-estado-atributos-e-variaveis
- [x] 04-encapsulamento-e-acesso
- [x] 05-composicao
- [x] 06-heranca
- [ ] 07-polimorfismo
- [ ] 08-abstracao-e-interfaces
- [ ] 09-metodos-object (equals, hashCode, toString)
- [ ] 10-imutabilidade

### Módulo 2 — Java Moderno

- [ ] 01-var
- [ ] 02-records
- [ ] 03-enums
- [ ] 04-final-e-static
- [ ] 05-optional
- [ ] 06-sealed-classes
- [ ] 07-pattern-matching
- [ ] 08-text-blocks

### Módulo 3 — Arrays e Collections

- [ ] 01-arrays-e-listas
- [ ] 02-conjuntos
- [ ] 03-mapas
- [ ] 04-filas-e-deques
- [ ] 05-iteracao-e-ordenacao

### Módulo 4 — Generics

- [ ] 01-classes-e-metodos-genericos
- [ ] 02-wildcards-e-bounds
- [ ] 03-type-erasure

### Módulo 5 — Exceções

- [ ] 01-hierarquia-e-tipos
- [ ] 02-tratamento-de-erros
- [ ] 03-excecoes-customizadas

### Módulo 6 — Java Funcional

- [ ] 01-interfaces-funcionais
- [ ] 02-lambdas-e-method-references
- [ ] 03-funcoes-padrao-jdk

### Módulo 7 — Streams

- [ ] 01-fundamentos-e-pipeline
- [ ] 02-operacoes-intermediarias
- [ ] 03-operacoes-terminais-e-collectors

### Módulo 8 — Concorrência

- [ ] 01-threads-e-ciclo-de-vida
- [ ] 02-executors-e-futures
- [ ] 03-sincronizacao-e-locks
- [ ] 04-completable-future-e-virtual-threads

### Módulo 9 — JVM

- [ ] 01-arquitetura-e-execucao
- [ ] 02-gerenciamento-de-memoria
- [ ] 03-garbage-collector

### Módulo 10 — Algoritmos e Estruturas de Dados

- [ ] 01-complexidade-big-o
- [ ] 02-algoritmos-busca-e-ordenacao
- [ ] 03-estruturas-lineares
- [ ] 04-estruturas-nao-lineares

### Módulo 11 — Banco de Dados

- [ ] 01-sql-e-modelagem
- [ ] 02-transacoes-e-acid
- [ ] 03-indices-e-otimizacao
- [ ] 04-jdbc

### Módulo 12 — Engenharia de Software

- [ ] 01-principios-design
- [ ] 02-design-patterns
- [ ] 03-testes-e-refatoracao

### Módulo 13 — Arquitetura

- [ ] 01-padroes-arquiteturais
- [ ] 02-design-de-apis-e-rest
- [ ] 03-mensageria-e-eventos

### Módulo 14 — Spring

- [ ] 01-spring-core-e-ioc
- [ ] 02-spring-boot-e-web
- [ ] 03-spring-data-jpa
- [ ] 04-spring-security

### Módulo 15 — Spring Internals

- [ ] 01-bean-lifecycle-e-factories
- [ ] 02-proxies-e-aop
- [ ] 03-auto-configuration-internals

---

## Estado Atual

_Atualizado em 24/11/2026._

- **Módulo:** 1 — Programação Orientada a Objetos
- **Assunto atual:** Polimorfismo (`07-polimorfismo`)
- **Etapa:** Correção / Consolidação
- **Feito:**
  - Teoria anotada em `polimorfismo.md` (seções 1 a 9).
  - Exercício com lista de `Animal`, upcasting e downcasting.
  - Downcast seguro com `instanceof` nas duas formas: verificação + cast explícito, e pattern matching (`instanceof Dog d`).
- **Pendente para fechar o tópico:**
  - ~~Declarar a lista como `List<Animal>`~~: **concluído**. `List` é o contrato e `ArrayList` é a implementação. Pela referência `List`, só os métodos do contrato ficam acessíveis (`trimToSize()` não compila). Trocar a implementação muda só a linha do `new`. Falta anotar isso na seção 5 do `polimorfismo.md`.
  - Revisar as perguntas de consolidação, que ainda têm lacunas:
    1. ~~Diferença entre **compilar** e **rodar** no cast~~: **concluído**. Um `(Dog)` sobre uma referência `Animal` compila e falha em execução com `ClassCastException`. Sobre uma referência `Cat`, falha na compilação, porque são classes irmãs. O compilador só olha o tipo da referência. A JVM confere o objeto real. Regra: o cast roda se o objeto criado no `new` for do tipo do cast ou de uma subclasse dele. Testado com hierarquias invertidas (`Cat extends Dog`: roda, é upcast; `Dog extends Cat`: `ClassCastException`). Verificação final acertada em 26/11/2026. Seção 10 escrita no `polimorfismo.md`, incluindo o cast entre irmãs.
    2. Quem escolhe o método na **sobrescrita** (JVM, em tempo de execução) e na **sobrecarga** (compilador, pelo tipo da referência).
    3. `feed(Animal)` vs `feed(Dog)` chamado com `Animal x = new Dog()`: entender por que imprime "animal".
    4. Por que um `Animal` genérico com `makeSound()` imprimindo "Emitir som" é um problema de design. Essa pergunta faz a ponte para o tópico 08.
- **Próximo objetivo:** `08-abstracao-e-interfaces`, começando pela classe abstrata (`abstract class Animal`, `abstract void makeSound()`).

### Pendências gerais

- `06-heranca`: a troca de `heranca.txt` por `heranca.md` ainda não foi commitada.
- `07-polimorfismo`: tópico inteiro ainda não commitado.

---

## Princípio Final

- Não estudar para terminar a trilha. **Estudar para compreender.**
- Não construir por construir. **Construir quando a prática realmente ajudar a consolidar o conhecimento.**
- Não decorar soluções. **Aprender a raciocinar sobre os problemas.**
- Não depender da mentoria para sempre. **Usá-la para desenvolver autonomia.**
