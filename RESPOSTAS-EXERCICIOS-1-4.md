# Exercícios de Design Patterns — Singleton

## Exercício 1: Aplicações

Para cada cenário abaixo, indique se o padrão Singleton é apropriado ou não e justifique em 2–3 frases.

### 1. Serviço de configurações da aplicação

Um serviço de configurações da aplicação que carrega propriedades de um arquivo (`application.properties`) e é lido por vários módulos de um sistema web.

**R:** Faz sentido usar Singleton. As configurações da aplicação devem ser únicas e compartilhadas entre os módulos, evitando valores diferentes espalhados pelo sistema. Uma única instância também evita carregamentos desnecessários do arquivo de propriedades.

### 2. Gerenciador de conexões HTTP

Um componente responsável por gerenciar conexões HTTP para chamadas a APIs externas, onde diferentes partes do sistema podem precisar de configurações de timeout e autenticação distintas.

**R:** Não faz sentido usar Singleton. Nesse caso, diferentes partes do sistema precisam de configurações próprias de timeout e autenticação. Usar uma única instância poderia limitar essa flexibilidade e aumentar o acoplamento entre os componentes.

### 3. Logger central

Um logger central que registra eventos da aplicação em arquivo/console, usado por dezenas de classes diferentes.

**R:** Faz sentido usar Singleton. O logger é um recurso central que pode ser utilizado por diversas classes, mantendo uma única instância para registrar os eventos. Isso facilita o compartilhamento do recurso e evita a criação desnecessária de vários loggers.

### 4. Usuário autenticado atual

Uma classe que representa o usuário autenticado atual em um sistema web com múltiplos usuários acessando simultaneamente.

**R:** Não faz sentido usar Singleton. O usuário autenticado não é único na aplicação, pois vários usuários podem acessar o sistema ao mesmo tempo. Uma instância global poderia compartilhar indevidamente os dados de um usuário com os demais.

### 5. Cache em memória

Um cache em memória compartilhado entre vários serviços do back-end, que armazena dados frequentemente lidos do banco.

**R:** Faz sentido usar Singleton. Um cache em memória pode ser compartilhado entre diferentes serviços para que todos acessem os mesmos dados armazenados. Como pode haver vários acessos simultâneos, a implementação também deve considerar segurança em ambientes concorrentes.

---

## Exercício 2: Analogia

Crie uma analogia própria para explicar o padrão Singleton para alguém que não é da área de TI.

### 1. Situação do mundo real

Descreva uma situação do mundo real em que exista algo que deve ser único e que seja acessado por várias pessoas ou locais diferentes.

**R:** Uma boa analogia seria o placar oficial de uma partida de futebol. Existe apenas um resultado oficial da partida, mas ele é consultado por várias pessoas e lugares, como árbitros, jogadores, torcedores, telões do estádio e equipes de transmissão.

### 2. Relação com o Singleton

Explique por que essa analogia representa bem a ideia de única instância e de ponto global de acesso.

**R:** O placar oficial representa a única instância, pois deve existir apenas um resultado válido para aquela partida. Os diferentes locais que consultam esse mesmo resultado representam o ponto global de acesso, já que todos precisam obter a informação a partir da mesma fonte.

### 3. Limitação da analogia

Indique também uma limitação da sua analogia, ou seja, algo que não encaixa perfeitamente com o padrão.

**R:** Na vida real, podem existir vários painéis e sistemas exibindo o placar ao mesmo tempo, enquanto no Singleton existe apenas uma instância do objeto. Portanto, a analogia representa melhor a ideia de uma fonte única de informação do que a implementação técnica do padrão.

---

## Exercício 3: Anti-pattern

Considere o código Java abaixo, usado em uma aplicação desktop de vendas:

```java
public class CarrinhoDeComprasSingleton {

    private static CarrinhoDeComprasSingleton instancia;

    private List<Item> itens = new ArrayList<>();

    private CarrinhoDeComprasSingleton() { }

    public static CarrinhoDeComprasSingleton getInstancia() {
        if (instancia == null) {
            instancia = new CarrinhoDeComprasSingleton();
        }
        return instancia;
    }

    public void adicionarItem(Item item) {
        itens.add(item);
    }

    public List<Item> getItens() {
        return itens;
    }

    // ...outros métodos de regras de negócio...
}
```

Em uma versão futura, essa aplicação passa a ser multiusuário, em que cada cliente faz login com sua conta, possivelmente em paralelo.

### 1. Problema arquitetural

Por que esse uso de Singleton é um problema arquitetural nesse cenário?

**R:** Esse Singleton se torna um problema arquitetural porque o carrinho não é um recurso único da aplicação. Cada usuário precisa ter seu próprio carrinho, mas o Singleton mantém uma única instância e um estado global compartilhado entre todos.

### 2. Possíveis bugs

Que tipo de bugs ou comportamentos estranhos podem acontecer quando vários usuários utilizarem o sistema ao mesmo tempo?

**R:** Podem ocorrer mistura e perda de dados entre usuários. Por exemplo, um cliente pode visualizar ou remover itens adicionados por outro, além de poderem ocorrer problemas de concorrência caso dois usuários alterem a lista ao mesmo tempo.

### 3. Outra abordagem de design

Sugira outra abordagem de design para o carrinho, sem usar Singleton, e explique, em linhas gerais, como as instâncias deveriam ser gerenciadas.

**R:** Uma abordagem melhor é criar uma instância de `CarrinhoDeCompras` para cada usuário ou sessão. Ao fazer login, cada cliente teria seu próprio carrinho, que seria mantido enquanto sua sessão estivesse ativa e não seria compartilhado com os demais usuários.

---

## Exercício 4: Exemplo real

**Projeto:** Apache Spark  
**Arquivo:** `JavaRecoverableNetworkWordCount`

O Apache Spark é um framework de processamento distribuído de dados em larga escala. No arquivo indicado, há uma classe que implementa um contador de palavras que pode ser recuperado após falhas.

### 1. Funcionalidades implementadas

Procure explicar, em linhas gerais, quais funcionalidades estão implementadas nesse exemplo.

**R:** O exemplo recebe textos pela rede e realiza a contagem das palavras em intervalos de um segundo. Além disso, utiliza checkpoint para recuperar o processamento após falhas, ignora determinadas palavras através de uma lista compartilhada e utiliza um acumulador para contar quantas palavras foram descartadas.

### 2. Classes que podem ser consideradas Singletons

Quais as classes presentes nesse arquivo que podem ser consideradas Singletons, como vimos em aula? Justifique sua resposta.

**R:** As classes `JavaWordExcludeList` e `JavaDroppedWordsCounter` aplicam a ideia de Singleton, pois cada uma mantém um objeto em um campo `static instance` e o fornece através do método `getInstance()`. A primeira controla uma única variável `Broadcast` com a lista de palavras excluídas, enquanto a segunda mantém um único `LongAccumulator` para contar as palavras descartadas.

### 3. Thread-safety

As soluções apresentadas no código são thread-safe? Explique o porquê.

**R:** Sim. As duas implementações utilizam `volatile` no campo `instance` e um bloco `synchronized`, garantindo que duas threads não criem a instância simultaneamente. Dessa forma, apenas uma thread realiza a criação enquanto as demais reutilizam o objeto já criado.

### 4. Dupla verificação de `instance == null`

Por que há duas verificações de `if (instance == null)` no método `getInstance()`? Podemos considerar essa estratégia desperdício de recursos? Justifique sua resposta.

**R:** O primeiro `if` evita entrar no bloco `synchronized` quando a instância já existe, enquanto o segundo verifica novamente porque outra thread pode ter criado a instância enquanto a thread atual aguardava para entrar no bloco sincronizado. Não é considerado desperdício de recursos, pois a primeira verificação é simples e justamente reduz o custo da sincronização depois que a instância já foi criada. O segundo `if` é necessário para impedir que duas threads criem objetos diferentes durante a inicialização.
