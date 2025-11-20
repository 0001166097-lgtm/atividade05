import java.util.Scanner;

public class main1 {
    public static void main(String[] args) {

        Scanner leia = new Scanner(System.in);

        System.out.print("Quantos produtos deseja cadastra? ");
        while (!leia.hasNextInt()) {
            System.out.println("Entrada invalida, digite um número inteiro:");
            leia.next();
            System.out.print("Quantos produtos deseja cadastrar? ");
        }
        int quantidade = leia.nextInt();
        leia.nextLine();
        Produto[] produtos = new Produto[quantidade];
        Produto produtoCaro = null;

            for (int i = 0; i < quantidade; i++) {
                System.out.println("Produto " + (i + 1) + ":");

            System.out.print("Nome: ");
            String nome = leia.nextLine();

        double preco = 0.0;
        boolean precoValido = false;
        while (!precoValido) {
        System.out.print("Preço:");
    if (leia.hasNextDouble()) {
        preco = leia.nextDouble();
        precoValido = true;
} else {
        System.out.println("Preço inválido, digite um número decimal");
             leia.next();
                }
            }
            leia.nextLine();
            produtos[i] = new Produto(nome, preco);
            if (produtoCaro == null || preco > produtoCaro.getPreco()) {
            produtoCaro = produtos[i];
        }
    }
    System.out.println("---Produtos Cadastrados---");
        for (Produto produto : produtos) {
            produto.imprimirinfor();
    }

        System.out.println("--- resumo---");
        if (produtoCaro != null) {
        System.out.print("Produto mais caro: ");
        produtoCaro.imprimirinfor();
        } else {
            System.out.println("Nenhum produto cadastrado!");
        }
        leia.close();
    }

    }





