import java.util.*;
import java.time.*;

public class Main {
  public static void main(String[] args) {
    Biblioteca biblioteca = new Biblioteca();
    biblioteca.seedData();
    Scanner sc = new Scanner(System.in);
    while (true) {
      System.out.println("\nDeseja ver os livros disponíveis? (s/n)");
      String resp = sc.nextLine().trim();
      if (resp.equalsIgnoreCase("s")) {
        List<Livro> disponiveis = biblioteca.listarLivrosDisponiveis();
        if (disponiveis.isEmpty()) {
          System.out.println("Nenhum livro disponível no momento.");
          continue;
        }
        System.out.println("\nLivros disponíveis:");
        for (Livro l : disponiveis) {
          System.out.printf("ID: %d | %s — %s\n", l.getId(), l.getTitulo(), l.getAutor().getNome());
        }
        System.out.println("\nDigite o ID do livro que deseja emprestar:");
        String idStr = sc.nextLine().trim();
        int id;
        try {
          id = Integer.parseInt(idStr);
        } catch (NumberFormatException e) {
          System.out.println("ID inválido.");
          continue;
        }
        Livro livro = biblioteca.buscarLivroPorId(id);
        if (livro == null) {
          System.out.println("Livro não encontrado.");
          continue;
        }
        if (!livro.isDisponivel()) {
          System.out.println("Esse livro não está disponível para empréstimo.");
          continue;
        }
        System.out.println("Digite seu nome:");
        String nome = sc.nextLine().trim();
        boolean ok = biblioteca.emprestarLivro(id, nome);
        if (ok) {
          System.out.println("\n✅ Livro emprestado com sucesso para " + nome + "!");
        } else {
          System.out.println("Erro ao emprestar o livro.");
        }
      } else if (resp.equalsIgnoreCase("n")) {
        System.out.println("Encerrando aplicação. Obrigado por usar a Livraria!");
        break;
      } else {
        System.out.println("Resposta inválida. Use 's' para sim ou 'n' para não.");
      }
    }
    sc.close();
  }
}