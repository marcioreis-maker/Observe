# Trabalho: Plataforma de vídeo on-demand usando Observer

## 1. Objetivo do programa

O objetivo é simular uma plataforma de vídeo on-demand, semelhante à Netflix, na qual os usuários podem ser notificados quando um novo filme ou série é adicionado ao catálogo.

O diferencial do sistema é que a notificação pode ser filtrada por gênero. Assim, cada usuário pode se inscrever apenas nos gêneros que deseja acompanhar, como ação, comédia, terror, anime e ficção científica. O usuário também pode decidir se quer receber ou não as notificações.

## 2. Padrão Observer

O padrão Observer é um padrão de projeto comportamental usado quando um objeto precisa avisar automaticamente vários outros objetos sobre uma mudança em seu estado.

Ele estabelece uma dependência **um-para-muitos**:

- um objeto principal, chamado **Subject** ou **observado**, mantém o estado e a lista de interessados;
- vários objetos, chamados **Observers** ou **observadores**, registram-se nesse Subject;
- quando o estado do Subject muda, ele chama um método de notificação;
- cada Observer recebe a atualização e decide como reagir.

No projeto, a `PlataformaStreaming` é o **Subject**, pois armazena o catálogo e notifica os clientes quando um novo conteúdo é cadastrado. A classe `Usuario` é o **Observer**, pois recebe notificações de acordo com os gêneros em que está inscrita.

## 3. UML do sistema

```mermaid
classDiagram
direction LR

class Subject {
  <<interface>>
  +addObserver(genero, observer)
  +removeObserver(genero, observer)
  +notifyObservers(conteudo)
}

class Observer {
  <<interface>>
  +update(conteudo)
}

class PlataformaStreaming {
  -nome
  -catalogo
  -observersPorGenero
  +adicionarConteudo(conteudo)
  +addObserver(genero, observer)
  +removeObserver(genero, observer)
  +notifyObservers(conteudo)
}

class Usuario {
  -nome
  -notificacoesAtivas
  +inscrever(plataforma, genero)
  +cancelarInscricao(plataforma, genero)
  +ativarNotificacoes()
  +desativarNotificacoes()
  +update(conteudo)
}

class Conteudo {
  -titulo
  -tipo
  -genero
  +getTitulo()
  +getTipo()
  +getGenero()
}

class Genero {
  <<enumeration>>
  ACAO
  COMEDIA
  TERROR
  ANIME
  FICCAO_CIENTIFICA
}

class TipoConteudo {
  <<enumeration>>
  FILME
  SERIE
}

Subject <|.. PlataformaStreaming
Observer <|.. Usuario
PlataformaStreaming "1" o-- "*" Conteudo
PlataformaStreaming "1" --> "*" Observer : notifica por genero
Usuario --> Subject : assina/cancela
Conteudo --> Genero
Conteudo --> TipoConteudo
```

## 4. Explicação do UML

A interface `Subject` representa o objeto observado. Ela define os métodos `addObserver`, `removeObserver` e `notifyObservers`.

A classe `PlataformaStreaming` é o `ConcreteSubject`. Ela implementa `Subject`, guarda o catálogo e mantém uma lista de observadores por gênero. Quando um novo filme ou série é adicionado, o método `adicionarConteudo` altera o estado da plataforma e chama `notifyObservers`.

A interface `Observer` define o método `update`, chamado quando a plataforma envia uma notificação.

A classe `Usuario` é o `ConcreteObserver`. Cada usuário possui um nome, pode ativar ou desativar notificações e pode se inscrever em um ou mais gêneros. Quando recebe uma atualização, exibe a notificação apenas se as notificações estiverem ativas.

## 5. Funcionamento do programa

1. A plataforma `StreamFlix` é criada.
2. Cinco usuários são criados: Ana, Bruno, Carla, Diego e Elisa.
3. Cada usuário se inscreve em um ou mais gêneros.
4. Quando a plataforma adiciona um conteúdo novo, esse conteúdo passa a fazer parte do catálogo.
5. A plataforma verifica o gênero do conteúdo e notifica somente os usuários inscritos naquele gênero.
6. Cada usuário recebe a chamada do método `update`.
7. Se o usuário estiver com notificações ativas, a mensagem é exibida.
8. Se o usuário tiver desativado as notificações, ele ignora o aviso.
9. Um usuário também pode cancelar a inscrição em um gênero específico.

## 6. Exemplo com 5 clientes

| Cliente | Gêneros escolhidos |
| --- | --- |
| Ana | Ação e ficção científica |
| Bruno | Comédia e anime |
| Carla | Terror e ficção científica |
| Diego | Anime, ação e terror |
| Elisa | Ficção científica e comédia |

| Novo conteúdo | Gênero | Usuários notificados |
| --- | --- | --- |
| John Wick 4 | Ação | Ana e Diego |
| Brooklyn Nine-Nine | Comédia | Bruno e Elisa |
| Demon Slayer | Anime | Bruno e Diego |
| O Exorcista | Terror | Carla e Diego |
| Duna | Ficção científica | Ana, Carla e Elisa |
| One Piece | Anime | Diego recebe; Bruno ignora porque desativou as notificações |
| Invocação do Mal | Terror | Carla recebe; Diego não recebe porque cancelou terror |

## 7. Conclusão

O padrão Observer é adequado para esse sistema porque a plataforma precisa avisar vários usuários sempre que seu estado muda, ou seja, sempre que um novo conteúdo entra no catálogo.

O uso de inscrição por gênero deixa o exemplo mais próximo de uma plataforma real, pois evita enviar notificações desnecessárias. Além disso, o usuário pode cancelar inscrições ou desativar notificações, mostrando que os observadores podem ser adicionados, removidos ou ignorar atualizações sem alterar a estrutura da plataforma.
