package br.com.streamflix;

public class Usuario implements Observer {
    private final String nome;
    private boolean notificacoesAtivas = true;

    public Usuario(String nome) {
        this.nome = nome;
    }

    public void inscrever(PlataformaStreaming plataforma, Genero genero) {
        plataforma.addObserver(genero, this);
        System.out.println(nome + " se inscreveu no gênero: " + genero);
    }

    public void cancelarInscricao(PlataformaStreaming plataforma, Genero genero) {
        plataforma.removeObserver(genero, this);
        System.out.println(nome + " cancelou a inscrição no gênero: " + genero);
    }

    public void ativarNotificacoes() {
        notificacoesAtivas = true;
        System.out.println(nome + " ativou as notificações.");
    }

    public void desativarNotificacoes() {
        notificacoesAtivas = false;
        System.out.println(nome + " desativou as notificações.");
    }

    @Override
    public void update(Conteudo conteudo) {
        if (!notificacoesAtivas) {
            System.out.println(nome + " não recebeu a notificação porque desativou os avisos.");
            return;
        }

        System.out.println(nome + " recebeu notificação: novo " + conteudo);
    }
}
