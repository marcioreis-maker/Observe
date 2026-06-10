# Plataforma de vídeo on-demand usando Observer

Projeto Maven para simular uma plataforma de streaming que notifica usuários quando novos filmes ou séries são adicionados ao catálogo.

O projeto usa o padrão **Observer**:

- `Subject`: interface do objeto observado.
- `Observer`: interface dos observadores.
- `PlataformaStreaming`: objeto observado, responsável por cadastrar conteúdos e notificar usuários.
- `Usuario`: observador, responsável por receber ou ignorar notificações.
- `Conteudo`: representa filme ou série.
- `Genero`: define os gêneros disponíveis para inscrição.

## Como abrir no IntelliJ

1. Abra o IntelliJ IDEA.
2. Clique em `File > Open`.
3. Selecione a pasta `observer-streamflix-maven`.
4. Aguarde o Maven importar o projeto.
5. Execute a classe `br.com.streamflix.Main`.

## Como executar pelo terminal

```bash
mvn clean compile exec:java
```

## Gêneros disponíveis

- Ação
- Comédia
- Terror
- Anime
- Ficção científica

## Exemplo

O programa cria cinco clientes:

| Cliente | Gêneros escolhidos |
| --- | --- |
| Ana | Ação e ficção científica |
| Bruno | Comédia e anime |
| Carla | Terror e ficção científica |
| Diego | Anime, ação e terror |
| Elisa | Ficção científica e comédia |

Quando a plataforma adiciona um conteúdo, somente os usuários inscritos no gênero daquele conteúdo são notificados.
