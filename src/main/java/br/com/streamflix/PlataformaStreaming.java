package br.com.streamflix;

import java.util.ArrayList;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

public class PlataformaStreaming implements Subject {
    private final String nome;
    private final List<Conteudo> catalogo = new ArrayList<>();
    private final Map<Genero, List<Observer>> observersPorGenero = new EnumMap<>(Genero.class);

    public PlataformaStreaming(String nome) {
        this.nome = nome;

        for (Genero genero : Genero.values()) {
            observersPorGenero.put(genero, new ArrayList<>());
        }
    }

    public void adicionarConteudo(Conteudo conteudo) {
        catalogo.add(conteudo);
        System.out.println("\n[" + nome + "] Novo conteúdo adicionado: " + conteudo);
        notifyObservers(conteudo);
    }

    @Override
    public void addObserver(Genero genero, Observer observer) {
        List<Observer> observers = observersPorGenero.get(genero);

        if (!observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void removeObserver(Genero genero, Observer observer) {
        observersPorGenero.get(genero).remove(observer);
    }

    @Override
    public void notifyObservers(Conteudo conteudo) {
        List<Observer> observers = observersPorGenero.get(conteudo.getGenero());

        if (observers.isEmpty()) {
            System.out.println("Nenhum usuário inscrito em " + conteudo.getGenero() + ".");
            return;
        }

        for (Observer observer : observers) {
            observer.update(conteudo);
        }
    }

    public List<Conteudo> getCatalogo() {
        return new ArrayList<>(catalogo);
    }
}
