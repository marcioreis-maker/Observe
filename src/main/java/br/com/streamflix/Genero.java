package br.com.streamflix;

public enum Genero {
    ACAO("Ação"),
    COMEDIA("Comédia"),
    TERROR("Terror"),
    ANIME("Anime"),
    FICCAO_CIENTIFICA("Ficção científica");

    private final String descricao;

    Genero(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
