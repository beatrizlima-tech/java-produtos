// Identificação do pacote
package main;

import java.time.LocalDateTime;
import java.util.Scanner;
import java.util.UUID;

import entities.Produto;
import repositories.ProdutoRepository;

import java.util.Locale;


// Declaração da classe
public class Main {

	/*
	 * Método para executar a classe que é utilizado como ponto de partida para
	 * rodar todo o mundo
	 */

	public static void main(String[] args) {

		System.out.println("\nSISTEMA DE CADASTRO DO PRODUTO\n");
		System.out.println("Preencha os campos para incluir um produto.");

		// Criando um objeto da classe Scanner
		var scanner = new Scanner(System.in);
		scanner.useLocale(Locale.US);

		// Criando um objeto da classe Produto
		var produto = new Produto();

		// Preenchendo os atributos do produto

		produto.setId(UUID.randomUUID());
		produto.setDataCadastro(LocalDateTime.now());

		System.out.print("INFORME O NOME DO PRODUTO.....: ");
		produto.setNome(scanner.nextLine());
		System.out.print("INFORME O PREÇO...............: ");
		produto.setPreco(scanner.nextDouble());
		scanner.nextLine();
		System.out.print("INFORME A QUANTIDADE..........: ");
		produto.setQuantidade(scanner.nextInt());
		scanner.nextLine();
		System.out.print("INFORME A MARCA...............: ");
		produto.setMarca(scanner.nextLine());

		// Imprimindo os dados do produto no prompt

		System.out.println("\nDados do produto: ");
		System.out.println("Id................: " + produto.getId());
		System.out.println("Nome..............: " + produto.getNome());
		System.out.println("Preço.............: " + produto.getPreco());
		System.out.println("Quantidade........: " + produto.getQuantidade());
		System.out.println("Marca.............: " + produto.getMarca());
		System.out.println("Cadastrado em.....: " + produto.getDataCadastro());
		
		// Criando um objeto da classe ProdutoRepository
		var produtoRepo = new ProdutoRepository();
		
		// Enviando o produto para ser gravado em arquivo
		produtoRepo.salvar(produto);
		produtoRepo.lerArquivo();
		
		scanner.close();
	}

}
