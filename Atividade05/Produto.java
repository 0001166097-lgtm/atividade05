public class Produto {
    private String nome;
    private double preco;
    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }

    public String getNome() {
        return nome;
    }

    public double getPreco() {
        return preco;
    }
    public void imprimirinfor(){
        System.out.printf("Produto: %s | Preço: %.2f%n", nome, preco);
    }




}
