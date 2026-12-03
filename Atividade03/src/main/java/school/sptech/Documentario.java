package school.sptech;

public class Documentario extends Filme {
    private String tema;

    public Documentario(String titulo, Integer ano, Integer duracao, String sinopse, Double nota, Genero genero, Diretor diretor, String tema) {
        super(titulo, ano, duracao, sinopse, nota, genero, diretor);
        this.tema = tema;
    }

    public String getTema() {
        return tema;
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Tema: " + tema);
    }
}
