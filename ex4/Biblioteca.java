import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Gerencia uma coleção de livros.
 * Responsável por encontrar livros e gerenciar empréstimos.
 */
public class Biblioteca {
    private final List<Livro> livros;
    
    public Biblioteca() {
        this.livros = new ArrayList<>();
    }
    
    public void adicionarLivro(String titulo) {
        Livro livro = new Livro(titulo);
        livros.add(livro);
    }
    
    public void emprestarLivro(String titulo) {
        Livro livro = buscarPorTitulo(titulo);
        if (livro == null) {
            throw new IllegalArgumentException("Livro '" + titulo + "' não encontrado");
        }
        livro.emprestar();
    }
    
    public void devolverLivro(String titulo) {
        Livro livro = buscarPorTitulo(titulo);
        if (livro == null) {
            throw new IllegalArgumentException("Livro '" + titulo + "' não encontrado");
        }
        livro.devolver();
    }
    
    private Livro buscarPorTitulo(String titulo) {
        return livros.stream()
            .filter(l -> l.getTitulo().equals(titulo))
            .findFirst()
            .orElse(null);
    }
    
    public List<Livro> getLivros() {
        return new ArrayList<>(livros);
    }
}
