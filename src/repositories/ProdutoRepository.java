package repositories;

import java.io.File;
import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.Scanner;

import entities.Produto;

/*
 * Classe para salvar os dados do produto
 * em arquivos de extensão TXT 
 */

public class ProdutoRepository {

	public void salvar(Produto produto) {
		
		try { //tentativa
			
			// Criando um arquivo para salvar os dados do produto
			
			var print = new PrintWriter(new FileWriter("produtos.txt", true));
			
			// Escrevendo os dados do cliente no arquivo
			print.write(produto.getId() + "\n");
			print.write(produto.getNome() + "\n");
			print.write(produto.getPreco() +"\n");
			print.write(produto.getQuantidade() + "\n");
			print.write(produto.getMarca() + "\n");
			print.write(produto.getDataCadastro() + "\n");
			
			print.write("\n");
			
			
			print.close();
			
			System.out.println("\nDados gravados com sucesso!");
		
		}
		
		catch(Exception e) { // captura do erro (exceção)
			System.out.println("\nFalha ao gravar o arquivo!");
			
		}
		
	}
	
	public void lerArquivo() {
		
		try {
		
			var scanner = new Scanner(new File("produtos.txt"));
			
			System.out.println("\nDADOS SALVOS NO ARQUIVO: \n");
			
			while (scanner.hasNextLine()) {
				System.out.println(scanner.nextLine());
			}
			
			scanner.close();
			
		}
		
		catch (Exception e) {
			System.out.println("\nERRO AO LER O ARQUIVO!");
		}
	}
}
