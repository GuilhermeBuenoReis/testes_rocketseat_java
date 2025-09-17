import java.time.LocalDateTime;

class Emprestimo {
  private int id;
  private Livro livro;
  private String clienteNome;
  private LocalDateTime dataEmprestimo;
  private LocalDateTime dataDevolucao;

  public Emprestimo(int id, Livro livro, String clienteNome, LocalDateTime dataEmprestimo) {
    this.id = id;
    this.livro = livro;
    this.clienteNome = clienteNome;
    this.dataEmprestimo = dataEmprestimo;
    this.dataDevolucao = null;
  }

  public int getId() {
    return id;
  }

  public Livro getLivro() {
    return livro;
  }

  public String getClienteNome() {
    return clienteNome;
  }

  public LocalDateTime getDataEmprestimo() {
    return dataEmprestimo;
  }

  public LocalDateTime getDataDevolucao() {
    return dataDevolucao;
  }

  public void setDataDevolucao(LocalDateTime dataDevolucao) {
    this.dataDevolucao = dataDevolucao;
  }
}