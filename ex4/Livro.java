/**
 * Representa um livro com seu título e estado de disponibilidade.
 * Responsável por gerenciar seu próprio estado.
 */
public class Livro {
    private final String titulo;
    private boolean disponivel;
    
    public Livro(String titulo) {
        if (titulo == null || titulo.trim().isEmpty()) {
            throw new IllegalArgumentException("Título do livro não pode ser vazio");
        }
        this.titulo = titulo;
        this.disponivel = true; // Livro começa disponível
    }
    
    public String getTitulo() {
        return titulo;
    }
    
    public boolean estaDisponivel() {
        return disponivel;
    }
    
    public void emprestar() {
        if (!disponivel) {
            throw new IllegalStateException("Livro '" + titulo + "' não está disponível");
        }
        this.disponivel = false;
    }
    
    public void devolver() {
        if (disponivel) {
            throw new IllegalStateException("Livro '" + titulo + "' já está disponível");
        }
        this.disponivel = true;
    }
}
