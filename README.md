# Sistema Central de Alertas de Emergência

Este projeto implementa um Sistema Central de Alertas utilizado por diferentes
órgãos de segurança: Polícia, Bombeiros e SAMU.

A classe `CentralDeAlertas` foi implementada utilizando o padrão de projeto
Singleton.

## Por que utilizar Singleton?

Faz sentido utilizar Singleton porque deve existir apenas uma Central de Alertas
na aplicação, compartilhada entre todos os órgãos. Dessa forma, Polícia,
Bombeiros e SAMU acessam a mesma instância e, consequentemente, o mesmo
histórico de alertas.

O Singleton também fornece um ponto de acesso global e controlado por meio do
método `CentralDeAlertas.getInstancia()`, evitando que cada módulo crie sua
própria central utilizando `new`.

## O que aconteceria se cada órgão tivesse sua própria central?

Se cada órgão tivesse uma instância diferente da Central de Alertas, os dados
ficariam separados. Por exemplo, um alerta enviado pela Polícia poderia não
ser visualizado pelos Bombeiros ou pelo SAMU.

Isso causaria históricos diferentes entre os módulos e perderia o objetivo de
ter uma central única responsável por compartilhar as informações de
emergência.

## A implementação é thread-safe?

Sim. O método `getInstancia()` foi declarado como `synchronized`:

```java
public static synchronized CentralDeAlertas getInstancia() {
    if (instancia == null) {
        instancia = new CentralDeAlertas();
    }

    return instancia;
}