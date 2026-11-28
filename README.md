# Análise de Escopos no Spring Framework

## Sobre o projeto

Este projeto apresenta um experimento controlado sobre o gerenciamento de escopos de beans no Spring Framework, com foco na injeção de componentes `Prototype` em serviços `Singleton`.

O objetivo é observar a diferença entre a injeção direta de uma dependência e a utilização de um Scoped Proxy baseado em classe (`CGLIB`).

O experimento utiliza identificadores UUID para acompanhar a criação e a reutilização das instâncias durante chamadas sucessivas a um serviço.

## Cenários experimentais

### 1. Injeção direta de Prototype em Singleton

Um componente `TokenIdentificador` é configurado com o escopo `Prototype` e gera um UUID durante sua instanciação.

Esse componente é injetado diretamente em um serviço `Singleton` por meio de `@Autowired`.

Como a dependência é resolvida durante a criação do Singleton, a referência permanece armazenada no serviço durante todo o seu ciclo de vida.

Consequentemente, chamadas sucessivas ao método do serviço reutilizam a mesma instância de `TokenIdentificador`, produzindo o mesmo identificador UUID.

### 2. Utilização de Scoped Proxy

No segundo cenário, o componente `TokenIdentificador` continua configurado como `Prototype`, mas passa a utilizar um proxy baseado em classe:

```java
@Component
@Scope(
    value = "prototype",
    proxyMode = ScopedProxyMode.TARGET_CLASS
)
public class TokenIdentificador {
    // Implementação
}
```

Nesse caso, o Singleton mantém uma referência ao proxy, que encaminha as chamadas ao objeto-alvo.

Para componentes `Prototype`, cada chamada de método encaminhada pelo proxy resulta na criação de uma nova instância-alvo.

Assim, chamadas sucessivas ao método `getIdUnico()` produzem identificadores UUID distintos.

## Resultados observados

| Cenário | Comportamento observado |
|---|---|
| Injeção direta | Reutilização da mesma instância e do mesmo UUID. |
| Scoped Proxy (`TARGET_CLASS`) | Criação de uma nova instância-alvo a cada chamada encaminhada. |

O experimento demonstra como a utilização de proxies altera o comportamento de resolução de dependências entre componentes com diferentes escopos.

## Tecnologias

- Java 21
- Spring Boot 4.0.6
- Maven
- Spring Framework
- CGLIB
- Java UUID API

## Execução

Para compilar o projeto:

```bash
mvn clean package
```

Para iniciar a aplicação utilizando o plugin Maven do Spring Boot:

```bash
mvn spring-boot:run
```

Também é possível executar a classe principal diretamente pela IDE.

O contexto Spring é inicializado pela aplicação, sem necessidade de endpoints HTTP. As chamadas aos serviços são realizadas durante a execução do experimento.

## Considerações sobre o experimento

É importante observar que o escopo `Prototype` não equivale ao escopo `Request`.

O Scoped Proxy utilizado neste experimento obtém uma nova instância-alvo a cada invocação de método encaminhada. Portanto, ele não garante que diferentes chamadas dentro de uma mesma requisição HTTP compartilhem a mesma instância.

Além disso, as chamadas realizadas no experimento são sequenciais. Não foram conduzidos testes de concorrência.

## Contexto acadêmico

Este projeto integra um estudo sobre Reflection API, Inversão de Controle e mecanismos de proxy utilizados pelo Spring Framework, investigando experimentalmente o comportamento de dependências com diferentes escopos.
