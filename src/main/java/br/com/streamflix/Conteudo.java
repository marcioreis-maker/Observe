package br.com.streamflix;

public class Conteudo {
    private final String titulo;
    private final TipoConteudo tipo;
    private final Genero genero;

    public Conteudo(String titulo, TipoConteudo tipo, Genero genero) {
        this.titulo = titulo;
        this.tipo = tipo;
        this.genero = genero;
    }

    public String getTitulo() {
        return titulo;
    }

    public TipoConteudo getTipo() {
        return tipo;
    }

    public Genero getGenero() {
        return genero;
    }

    @Override
    public String toString() {
        return tipo + " \"" + titulo + "\" (" + genero + ")";
    }
}
