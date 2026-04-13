public class Produto {
    private String nome;
    private double preco;
    private int quantidade;
    private String categoria;

    public Produto() {
        this.nome = "Sem nome";
        this.preco = 0.0;
        this.quantidade = 0;
        this.categoria = "Geral";
    }

    public Produto(String nome, double preco, int quantidade, String categoria) {
        setNome(nome);
        setPreco(preco);
        setQuantidade(quantidade);
        setCategoria(categoria);
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        if (nome != null && !nome.isEmpty()) {
            this.nome = nome;
        }
    }

    public double getPreco() {
        return preco;
    }

    public void setPreco(double preco) {
        if (preco >= 0) {
            this.preco = preco;
        }
    }

    public int getQuantidade() {
        return quantidade;
    }

    public void setQuantidade(int quantidade) {
        if (quantidade >= 0) {
            this.quantidade = quantidade;
        }
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        if (categoria != null && !categoria.isEmpty()) {
            this.categoria = categoria;
        }
    }

    public double calcularValorTotal() {
        return preco * quantidade;
    }
    public boolean temEstoque() {
        return quantidade > 0;
    }
    public String toString() {
        return "Produto: " + nome +
               "\nPreço: R$ " + preco +
               "\nQuantidade: " + quantidade +
               "\nCategoria: " + categoria +
               "\nValor Total: R$ " + calcularValorTotal();
    }
}