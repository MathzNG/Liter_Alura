package br.com.alura.literatura.principal;

import br.com.alura.literatura.model.Autor;
import br.com.alura.literatura.model.DadosLivro;
import br.com.alura.literatura.model.Livro;
import br.com.alura.literatura.model.Result;
import br.com.alura.literatura.repository.AutorRepositorio;
import br.com.alura.literatura.repository.LivroRepositorio;
import br.com.alura.literatura.service.ConsumoAPI;
import br.com.alura.literatura.service.ConverteDados;

import java.util.*;

public class Principal {


    private ConsumoAPI consumo = new ConsumoAPI();
    private Scanner leitura = new Scanner(System.in);
    private final String ENDERECO = "https://gutendex.com/books/?search=";
    private ConverteDados converte = new ConverteDados();

    private List<Livro> livro = new ArrayList<>();
    private List<Autor> autor = new ArrayList<>();

    private Optional<Livro> livroBusca;
    private Optional<Autor> autorBusca;

    private AutorRepositorio autorRepositorio;
    private LivroRepositorio livroRepositorio;

    public Principal(LivroRepositorio livroRepositorio, AutorRepositorio autorRepositorio) {
        this.livroRepositorio = livroRepositorio;
        this.autorRepositorio = autorRepositorio;
    }


    public void exibeMenu() {

        var opcao = -1;
        while (opcao != 0) {

            System.out.println("""
                    ***MENU***
                    
                    *** Escolha a opção desejada: ***
                    
                    1° Buscar livro pelo titulo
                    2° Listar livros pelo titulo
                    3° Listar autores registrados
                    4° Listar autores vivos em um determinado ano
                    5° Listar livros em um detemrinado idioma
                    
                    0° Sair
                    
                    """);

            opcao = Integer.parseInt(leitura.nextLine());

            switch (opcao) {
                case 1:
                    buscarLivroPeloTitulo();
                    break;
                case 2:
                    listarLivrosPeloTitulo();
                    break;
                case 3:
                    listarAutoresRegistrados();
                    break;
                case 4:
                    listarAutoresVivosEmUmDeterminadoAno();
                    break;
                case 5:
                    listarLivrosEmUmDeterminadoIdioma();
                    break;
                case 0:
                    System.out.println("Aplicação parou!!");
                    break;
                default:
                    System.out.println("Está opção é inválida");

            }
        }
    }


    private DadosLivro getDadosLivro() {
        System.out.println("Digite o nome do livro para busca");
        var nomeLivro = leitura.nextLine();
        var json = consumo.obterDados(ENDERECO + nomeLivro.replace(" ", "%20"));
        System.out.println(json);
        Result dados = converte.obterDados(json, Result.class);

        for (DadosLivro dadosLivros : dados.resultado()) {

            String titulo = dadosLivros.titulo();
            System.out.println(titulo);
        }
        return dados.resultado().get(0);
    }

    private void buscarLivroPeloTitulo() {
        DadosLivro dados = getDadosLivro();
        if (!livroPresente(dados.titulo())) {
            Livro livro = new Livro(dados);
            System.out.println(livro);


            autorBusca = autorRepositorio.findByNomeContainingIgnoreCase(dados.autor().get(0).nome());
            if (autorBusca.isPresent()) {
                livro.setAutor(autorBusca.get());

            } else {
                Autor autor = new Autor(dados.autor().get(0));

                livro.setAutor(autor);

                List<Livro> listaLivros = new ArrayList<>();
                listaLivros.add(livro);
                livro.getAutor().setLivros(listaLivros);
            }
            autorRepositorio.save(livro.getAutor());
        }
    }


    private boolean livroPresente (String nomeLivro){
        livroBusca = livroRepositorio.findByTituloContainingIgnoreCase(nomeLivro);

            if (livroBusca.isPresent()){
                return true;
            } else {
                return false;
            }
    }


    private void listarLivrosPeloTitulo() {
        livro = livroRepositorio.findAll();
        livro.stream()
                .sorted(Comparator.comparing(Livro::getTitulo))
                .forEach(System.out::println);
    }



    private void listarAutoresRegistrados() {
            livro = livroRepositorio.findAll();

            livro.forEach(a ->
                    System.out.println(a.getAutor()));
//        autor = autorRepositorio.findAll();
//        System.out.println(autor.get(0).getLivros());
//        autor.forEach(a -> System.out.println(a.getLivros()));
    }

    private void listarAutoresVivosEmUmDeterminadoAno() {
//        System.out.println("Digite o ano para a busca: ");
//        Integer ano = leitura.nextInt();
//        List<Autor> autoresVivos = autorRepositorio.findByFalecimentoGreaterThan(ano);
//        System.out.println("Autores Vivos em " + ano + ": ");
//        autoresVivos.forEach(System.out::println);

        System.out.println("Digite o ano para a busca: ");
        Integer ano = leitura.nextInt();
        leitura.nextLine();

        List<Autor> autoresVivos = autorRepositorio.buscarAutoresVivosNoAno(ano);

        System.out.println("Autores vivos em " + ano + ": ");
        autoresVivos.forEach(System.out::println);
    }

    private void listarLivrosEmUmDeterminadoIdioma() {
        System.out.println("Escolha o idioma para buscar: ");
        var idiomaBusca = leitura.nextLine();
        List<Livro> livrosIdioma = livroRepositorio.findByIdiomaContainingIgnoreCase(idiomaBusca);
        System.out.println("Livros com o idioma" + idiomaBusca + ": ");
        livrosIdioma.forEach(System.out::println);
    }
}

