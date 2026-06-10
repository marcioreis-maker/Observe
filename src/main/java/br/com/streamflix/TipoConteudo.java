package br.com.streamflix;

public enum TipoConteudo {
    FILME("Filme"),
    SERIE("Série");

    private final String descricao;

    TipoConteudo(String descricao) {
        this.descricao = descricao;
    }

    @Override
    public String toString() {
        return descricao;
    }
}
