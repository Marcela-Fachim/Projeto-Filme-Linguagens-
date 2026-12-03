package school.sptech;

public class FilmeNacional extends Filme {
    private String idioma;

    public FilmeNacional(String titulo, Integer ano, Integer duracao, String sinopse, Double nota, Genero genero, Diretor diretor, String idioma) {
        super(titulo, ano, duracao, sinopse, nota, genero, diretor);
        this.idioma = idioma;
    }

    public String getIdioma() {
        return idioma;
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Idioma: " + idioma);
    }
}
