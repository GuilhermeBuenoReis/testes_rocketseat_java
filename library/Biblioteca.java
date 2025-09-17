
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Biblioteca {
  private List<Livro> livros = new ArrayList<>();
  private List<Autor> autores = new ArrayList<>();
  private List<Emprestimo> emprestimos = new ArrayList<>();
  private int nextLivroId = 1;
  private int nextAutorId = 1;
  private int nextEmprestimoId = 1;

  public void seedData() {
    Autor a1 = adicionarAutor("George Orwell", LocalDate.of(1903, 6, 25));
    adicionarLivro("1984", a1);
    Autor a2 = adicionarAutor("Paulo Coelho", LocalDate.of(1947, 8, 24));
    adicionarLivro("O Alquimista", a2);
    adicionarLivro("Dom Casmurro", adicionarAutor("Machado de Assis", LocalDate.of(1839, 6, 21)));
  }

  public Autor adicionarAutor(String nome, LocalDate nascimento) {
    Autor a = new Autor(nextAutorId++, nome, nascimento);
    autores.add(a);
    return a;
  }

  public Livro adicionarLivro(String titulo, Autor autor) {
    Livro l = new Livro(nextLivroId++, titulo, autor, false, null, null);
    livros.add(l);
    return l;
  }

  public List<Livro> listarLivrosDisponiveis() {
    List<Livro> res = new ArrayList<>();
    for (Livro l : livros) {
      if (l.isDisponivel())
        res.add(l);
    }
    return res;
  }

  public Livro buscarLivroPorId(int id) {
    for (Livro l : livros)
      if (l.getId() == id)
        return l;
    return null;
  }

  public boolean emprestarLivro(int livroId, String clienteNome) {
    Livro l = buscarLivroPorId(livroId);
    if (l == null || !l.isDisponivel())
      return false;
    l.setDisponivel(false);
    l.setDataAtualizacao(LocalDateTime.now());
    Emprestimo e = new Emprestimo(nextEmprestimoId++, l, clienteNome, LocalDateTime.now());
    emprestimos.add(e);
    return true;
  }

  public List<Emprestimo> getEmprestimos() {
    return emprestimos;
  }
}
