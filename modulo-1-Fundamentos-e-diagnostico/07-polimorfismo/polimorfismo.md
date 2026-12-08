# Java — Polimorfismo

## 1. O que é polimorfismo?

**Pergunta:** Por que o polimorfismo é útil?

**Resposta:**

O polimorfismo ajuda a padronizar comportamentos, reduzir a duplicação de código e facilitar a manutenção. Ele permite trabalhar com diferentes objetos por meio de um tipo comum, mesmo que cada um tenha sua própria implementação.

## 2. Sobrescrita e sobrecarga

**Pergunta:** Quando uma classe filha implementa seu próprio método que já existe na classe pai, estamos falando de sobrescrita ou sobrecarga?

**Resposta:**

Sobrescrita (`@Override`), pois a classe filha fornece sua própria implementação de um método herdado.

A sobrecarga (`Overload`) acontece quando temos métodos com o mesmo nome, mas com diferentes listas de parâmetros.

## 3. Tipo da referência e tipo do objeto

**Pergunta:** Em `Animal animal = new Dog()`, o que representa cada parte?

**Resposta:**

O objeto criado é um `Dog`, portanto possui os métodos herdados de `Animal` e também os métodos específicos de `Dog`. Porém, como a referência é do tipo `Animal`, só podemos acessar diretamente os métodos disponíveis nesse tipo.

**Pergunta:** Por que `animal.makeSound()` funciona, mas `animal.bark()` não compila?

**Resposta:**

Porque `makeSound()` está declarado em `Animal`, enquanto `bark()` existe somente em `Dog`. O tipo da referência determina quais métodos podemos acessar durante a compilação.

## 4. Upcasting

**Pergunta:** O que acontece em `Animal animal = new Dog()`?

**Resposta:**

O upcasting permite tratar um objeto de uma classe específica por meio de uma referência mais genérica. A conversão acontece automaticamente porque `Dog` herda de `Animal`.

## 5. Polimorfismo com listas

**Pergunta:** Por que conseguimos colocar objetos `Dog` e `Cat` em uma lista de `Animal` e chamar `makeSound()`?

**Resposta:**

A lista possui o tipo `Animal`, portanto aceita objetos dessa classe ou de classes que herdam dela. Cada objeto executa sua própria implementação sobrescrita de `makeSound()`.

Extra: Para criar uma lista, geralmente usamos o contrato List e ArrayList como objeto. Declarar ArrayList apenas quando for preciso usar algo que tem apenas no ArrayList. Caso haja necessidade de trocar de trocar a implemetação, só muda a linha do new.

## 6. Polimorfismo com interfaces

**Pergunta:** Por que faria sentido ter uma lista de `Flyable` contendo objetos `Bird` e `Airplane`?

**Resposta:**

Porque uma interface permite criar uma tipagem compartilhada entre classes que não precisam ter uma relação de herança. Ambas implementam o contrato `Flyable` e fornecem sua própria implementação do comportamento.

**Pergunta:** Qual a diferença entre herança e interface?

**Resposta:**

Herança representa uma relação de especialização, como `Dog` sendo um `Animal`. Interface representa um contrato de comportamento ou capacidade, como `Bird` e `Airplane` sendo `Flyable`.

## 7. Downcasting

**Pergunta:** O que é downcasting e quando ele é útil?

**Resposta:**

É a conversão de uma referência mais genérica para uma referência de um tipo mais específico. É útil quando já temos uma referência genérica apontando para um objeto específico e precisamos acessar funcionalidades exclusivas da classe concreta.

**Pergunta:** O que significa `(Dog)` em `Dog dog = (Dog) animal`?

**Resposta:**

É um cast, ou seja, uma conversão explícita que solicita ao Java que trate a referência como sendo do tipo `Dog`.

## 8. `instanceof`

**Pergunta:** Para que serve o operador `instanceof`?

**Resposta:**

Permite verificar se um objeto é compatível com determinado tipo antes de realizar um downcasting.

**Pergunta:** O que acontece quando usamos `animal instanceof Dog dog`, mas o objeto real é um `Cat`?

**Resposta:**

A condição será falsa, o bloco `if` não será executado e a variável `dog` não ficará disponível naquele fluxo de execução.

**Pergunta:** Por que conseguimos chamar `bark()` e `makeSound()` usando a referência `dog`, mas não conseguimos chamar `bark()` usando `animal`?

**Resposta:**

Porque `dog` possui o tipo `Dog`, permitindo acessar seus métodos específicos e os herdados. Já `animal` continua sendo uma referência `Animal`, que não permite acessar diretamente métodos exclusivos de `Dog`.

## 9. Quando utilizar polimorfismo?

**Pergunta:** Quando o polimorfismo é útil?

**Resposta:**

O polimorfismo ajuda na manutenção e na reutilização de código. Se não existem diferentes objetos com comportamentos que façam sentido compartilhar por meio de um tipo comum, talvez sua utilização não traga benefícios.

**Pergunta:** Se já existe previsão de adicionar outras formas de pagamento, faz sentido criar uma interface desde o início?

**Resposta:**

Sim. Se a expansão já está prevista nos requisitos, faz sentido criar uma interface desde o início. Assim, o serviço pode depender de um contrato comum e receber novas implementações sem precisar alterar sua lógica principal.

**Pergunta:** Por que utilizar classes que implementam `PaymentMethod` em vez de concentrar tudo em `if/else` no `PaymentService`?

**Resposta:**

Porque separar as implementações facilita a manutenção e evita concentrar muitos comportamentos específicos em uma única classe. Conforme o sistema cresce, essa separação facilita identificar onde cada alteração deve ser realizada.

## 10. Cast: compilação vs execução

### Atribuição incompatível

```java
Dog d = new Cat();
```

Quebra na hora de compilar, porque o objeto precisa ser do tipo da referência ou de uma subclasse dele.

### Cast entre classes irmãs

```java
Cat c = new Cat();
Dog d = (Dog) c;
```

Não compila. O compilador compara o tipo da referência com o tipo do cast, e as duas são classes irmãs.

### Cast que falha em execução

```java
Animal a = new Dog();
Cat c1 = (Cat) a;
```

Quebra em tempo de execução. A JVM compara o tipo do objeto criado no `new` com o tipo do cast. Se o objeto não for desse tipo ou de uma subclasse dele, lança `ClassCastException`.

### `instanceof`

Usado para checar a tipagem no downcast quando não há certeza do tipo do objeto. Isso não é necessário no upcast, pois é sempre seguro.