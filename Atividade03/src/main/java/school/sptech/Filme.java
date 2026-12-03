package school.sptech;

import java.util.List;
import java.util.ArrayList;

public class Filme {
    private String titulo;
    private Integer ano;
    private Integer duracao;
    private String sinopse;
    private Double nota;
    private Genero genero;
    private Diretor diretor;
    private List<Ator> atores;

    public Filme(String titulo, Integer ano, Integer duracao, String sinopse, Double nota, Genero genero, Diretor diretor) {
        this.titulo = titulo;
        this.ano = ano;
        this.duracao = duracao;
        this.sinopse = sinopse;
        this.nota = nota;
        this.genero = genero;
        this.diretor = diretor;
        this.atores = new ArrayList<>();
    }

    public String getTitulo() {
        return titulo;
    }

    public Integer getAno() {
        return ano;
    }

    public Integer getDuracao() {
        return duracao;
    }

    public String getSinopse() {
        return sinopse;
    }

    public Double getNota() {
        return nota;
    }

    public Genero getGenero() {
        return genero;
    }

    public Diretor getDiretor() {
        return diretor;
    }

    public List<Ator> getAtores() {
        return atores;
    }

    public void adicionarAtor(Ator ator) {
        atores.add(ator);
    }

    public void exibirInformacoes() {
        System.out.println("Título: " + titulo);
        System.out.println("Ano: " + ano);
        System.out.println("Duração: " + duracao + " minutos");
        System.out.println("Sinopse: " + sinopse);
        System.out.println("Nota: " + nota);
        System.out.println("Gênero: " + genero.getNome());
        System.out.println("Diretor: " + diretor.getNome());

        System.out.println("Atores:");

        for (Ator ator : atores) {
            System.out.println("- " + ator.getNome());
        }
    }
}


