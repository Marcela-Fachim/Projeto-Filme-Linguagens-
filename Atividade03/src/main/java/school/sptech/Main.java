package school.sptech;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        List<Filme> filmes = new ArrayList<>();

        int opcao = 0;

        while (opcao != 4) {

            System.out.println("\n==============================");
            System.out.println("      CATALOGO DE FILMES");
            System.out.println("==============================");
            System.out.println("1 - Cadastrar filme");
            System.out.println("2 - Listar filmes");
            System.out.println("3 - Buscar filme por titulo");
            System.out.println("4 - Sair");
            System.out.print("Escolha uma opcao: ");

            try {
                opcao = Integer.parseInt(scanner.nextLine());

                switch (opcao) {
                    case 1:
                        cadastrarFilme(scanner, filmes);
                        break;

                    case 2:
                        listarFilmes(filmes);
                        break;

                    case 3:
                        buscarFilme(scanner, filmes);
                        break;

                    case 4:
                        System.out.println("Programa encerrado!");
                        break;

                    default:
                        System.out.println("Opcao invalida!");
                }

            } catch (NumberFormatException e) {
                System.out.println("Digite um numero valido!");
            }
        }

        scanner.close();
    }

    public static void cadastrarFilme(
            Scanner scanner, List<Filme> filmes) {

        System.out.println("\n--- CADASTRO DE FILME ---");

        System.out.print("Titulo: ");
        String titulo = scanner.nextLine();

        System.out.print("Ano de lancamento: ");
        int ano = Integer.parseInt(scanner.nextLine());

        System.out.print("Duracao em minutos: ");
        int duracao = Integer.parseInt(scanner.nextLine());

        System.out.print("Sinopse: ");
        String sinopse = scanner.nextLine();

        System.out.print("Nota (0 a 10): ");
        double nota = Double.parseDouble(scanner.nextLine());

        System.out.print("Genero: ");
        String nomeGenero = scanner.nextLine();

        Genero genero = new Genero(
                nomeGenero, "Genero do filme");

        System.out.print("Nome do diretor: ");
        String nomeDiretor = scanner.nextLine();

        System.out.print("Nacionalidade do diretor: ");
        String nacionalidadeDiretor = scanner.nextLine();

        Diretor diretor = new Diretor(
                nomeDiretor, nacionalidadeDiretor);

        System.out.println("\nTipo de filme:");
        System.out.println("1 - Nacional");
        System.out.println("2 - Internacional");
        System.out.println("3 - Documentario");
        System.out.print("Escolha: ");

        int tipo = Integer.parseInt(scanner.nextLine());

        Filme filme;

        switch (tipo) {
            case 1:
                System.out.print("Idioma: ");
                String idioma = scanner.nextLine();

                filme = new FilmeNacional(
                        titulo, ano, duracao, sinopse,
                        nota, genero, diretor, idioma);
                break;

            case 2:
                System.out.print("Idioma original: ");
                String idiomaOriginal = scanner.nextLine();

                filme = new FilmeInternacional(
                        titulo, ano, duracao, sinopse,
                        nota, genero, diretor, idiomaOriginal);
                break;

            case 3:
                System.out.print("Tema do documentario: ");
                String tema = scanner.nextLine();

                filme = new Documentario(
                        titulo, ano, duracao, sinopse,
                        nota, genero, diretor, tema);
                break;

            default:
                System.out.println("Tipo invalido. Cadastro cancelado.");
                return;
        }

        System.out.print("Quantos atores deseja cadastrar? ");
        int quantidade = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < quantidade; i++) {

            System.out.println("\nAtor " + (i + 1));

            System.out.print("Nome: ");
            String nomeAtor = scanner.nextLine();

            System.out.print("Nacionalidade: ");
            String nacionalidadeAtor = scanner.nextLine();

            Ator ator = new Ator(nomeAtor, nacionalidadeAtor);

            filme.adicionarAtor(ator);
        }

        boolean salvo = FilmeDAO.salvar(filme);

        if (salvo) {
            filmes.add(filme);
            System.out.println("\nFilme cadastrado com sucesso e salvo no banco!");
        } else {
            System.out.println("\nNao foi possivel salvar o filme no banco.");
        }
    }

    public static void listarFilmes(List<Filme> filmes) {

        System.out.println("\n--- FILMES CADASTRADOS ---");

        if (filmes.isEmpty()) {
            System.out.println("Nenhum filme cadastrado.");
            return;
        }

        for (Filme filme : filmes) {
            System.out.println("\n------------------------------");
            filme.exibirInformacoes();
        }
    }

    public static void buscarFilme(
            Scanner scanner, List<Filme> filmes) {

        System.out.print("\nDigite o titulo que deseja buscar: ");
        String tituloBusca = scanner.nextLine();

        boolean encontrado = false;

        for (Filme filme : filmes) {
            if (filme.getTitulo().equalsIgnoreCase(tituloBusca)) {
                System.out.println("\nFilme encontrado!");
                filme.exibirInformacoes();
                encontrado = true;
            }
        }

        if (!encontrado) {
            System.out.println("Filme nao encontrado.");
        }
    }
}