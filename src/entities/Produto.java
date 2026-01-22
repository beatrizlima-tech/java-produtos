package entities;

import java.time.LocalDateTime;
import java.util.UUID;

/*
 * Definição da classe produto 
 */
public class Produto {

	// Atributos (campos)

	private UUID id;
	private String nome;
	private Double preco;
	private Integer quantidade;
	private String marca;
	private LocalDateTime dataCadastro;
	
	public UUID getId() {
		return id;
	}
	public String getNome() {
		return nome;
	}
	public Double getPreco() {
		return preco;
	}
	public Integer getQuantidade() {
		return quantidade;
	}
	public String getMarca() {
		return marca;
	}
	public LocalDateTime getDataCadastro() {
		return dataCadastro;
	}
	public void setId(UUID id) {
		this.id = id;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public void setPreco(Double preco) {
		this.preco = preco;
	}
	public void setQuantidade(Integer quantidade) {
		this.quantidade = quantidade;
	}
	public void setMarca(String marca) {
		this.marca = marca;
	}
	public void setDataCadastro(LocalDateTime dataCadastro) {
		this.dataCadastro = dataCadastro;
	}
	
	
}