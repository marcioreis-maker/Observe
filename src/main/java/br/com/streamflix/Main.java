package br.com.streamflix;

public class Main {
    public static void main(String[] args) {
        PlataformaStreaming plataforma = new PlataformaStreaming("StreamFlix");

        Usuario ana = new Usuario("Ana");
        Usuario bruno = new Usuario("Bruno");
        Usuario carla = new Usuario("Carla");
        Usuario diego = new Usuario("Diego");
        Usuario elisa = new Usuario("Elisa");

        ana.inscrever(plataforma, Genero.ACAO);
        ana.inscrever(plataforma, Genero.FICCAO_CIENTIFICA);

        bruno.inscrever(plataforma, Genero.COMEDIA);
        bruno.inscrever(plataforma, Genero.ANIME);

        carla.inscrever(plataforma, Genero.TERROR);
        carla.inscrever(plataforma, Genero.FICCAO_CIENTIFICA);

        diego.inscrever(plataforma, Genero.ANIME);
        diego.inscrever(plataforma, Genero.ACAO);
        diego.inscrever(plataforma, Genero.TERROR);

        elisa.inscrever(plataforma, Genero.FICCAO_CIENTIFICA);
        elisa.inscrever(plataforma, Genero.COMEDIA);

        plataforma.adicionarConteudo(new Conteudo("John Wick 4", TipoConteudo.FILME, Genero.ACAO));
        plataforma.adicionarConteudo(new Conteudo("Brooklyn Nine-Nine", TipoConteudo.SERIE, Genero.COMEDIA));
        plataforma.adicionarConteudo(new Conteudo("Demon Slayer", TipoConteudo.SERIE, Genero.ANIME));
        plataforma.adicionarConteudo(new Conteudo("O Exorcista", TipoConteudo.FILME, Genero.TERROR));
        plataforma.adicionarConteudo(new Conteudo("Duna", TipoConteudo.FILME, Genero.FICCAO_CIENTIFICA));

        bruno.desativarNotificacoes();
        plataforma.adicionarConteudo(new Conteudo("One Piece", TipoConteudo.SERIE, Genero.ANIME));

        diego.cancelarInscricao(plataforma, Genero.TERROR);
        plataforma.adicionarConteudo(new Conteudo("Invocação do Mal", TipoConteudo.FILME, Genero.TERROR));
    }
}
