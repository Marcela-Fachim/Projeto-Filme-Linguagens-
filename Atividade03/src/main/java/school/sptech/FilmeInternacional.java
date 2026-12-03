package school.sptech;

public class FilmeInternacional extends Filme {
    private String idiomaOriginal;

    public FilmeInternacional(String titulo, Integer ano, Integer duracao, String sinopse, Double nota, Genero genero, Diretor diretor, String idiomaOriginal) {
        super(titulo, ano, duracao, sinopse, nota, genero, diretor);
        this.idiomaOriginal = idiomaOriginal;
    }

    public String getIdiomaOriginal() {
        return idiomaOriginal;
    }

    @Override
    public void exibirInformacoes() {
        super.exibirInformacoes();
        System.out.println("Idioma original: " + idiomaOriginal);
    }
}
