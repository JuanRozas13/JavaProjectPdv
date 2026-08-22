package model;
import java.util.Date;
import java.time.LocalDate;

/**
 * 
 */
public class Cliente {
	//modelo de dados da tabela fornecedores

	public String getNome() {
		return nome;
	}
	public void setNome(String nome) {
		this.nome = nome;
	}
	public LocalDate getData_nascimento() {
		return data_nascimento;
	}
	public void setData_nascimento(LocalDate data_nascimento) {
		this.data_nascimento = data_nascimento;
	}
	public String getSexo() {
		return sexo;
	}
	public void setSexo(String sexo) {
		this.sexo = sexo;
	}
	public String getFone() {
		return fone;
	}
	public void setFone(String fone) {
		this.fone = fone;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public String getBairro() {
		return bairro;
	}
	public void setBairro(String bairro) {
		this.bairro = bairro;
	}
	public String getEndereco() {
		return endereco;
	}
	public void setEndereco(String endereco) {
		this.endereco = endereco;
	}
	private String nome;
	private LocalDate data_nascimento;
	private String sexo;
	private String fone;
	private String email;
	private String bairro;
	private String endereco;
	
	// gerar getters e setters de forma automática
	// botão direito -> source -> generate getters e setters

	
}
