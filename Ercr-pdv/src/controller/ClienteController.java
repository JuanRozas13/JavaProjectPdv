package controller;
import view.Main;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;
import java.text.DateFormat;
import java.time.format.DateTimeFormatter;

import javax.swing.JTextField;

import java.sql.Date;
import java.sql.ResultSet;

// importação de database
import database.Database;
// importação do modelo de dados
import model.Cliente;

public class ClienteController {
	// Intanciar o banco de dados
	private Database database;
	// Construtor
	public ClienteController() {
		// reutilizar o database no CRUD
		database = new Database();
	}

	// métodos (funções)CRUD

	// ==================================
	// Adicionar cliente (CRUD create)
	// ==================================

	public void adicionar(Cliente cliente) throws SQLException {
		// comando sql (passo1)
		String sql = """
				insert into clientes (nome, data_nascimento, sexo, fone, email, bairro, endereco)
				values(?,?,?,?,?,?,?)
				""";
		
		// abrir coxão com o banco (passo 2)
		Connection con = database.conectar();
		
		// executar o comando sql (passo 3)
		PreparedStatement stmt = con.prepareStatement(sql);
		// 1,2,3 = (?,?,?)
		stmt.setString(1, cliente.getNome());
		stmt.setDate(2, Date.valueOf(cliente.getData_nascimento()));
		stmt.setString(3, cliente.getSexo());
		stmt.setString(4, cliente.getFone());
		stmt.setString(5, cliente.getEmail());
		stmt.setString(6, cliente.getBairro());
		stmt.setString(7, cliente.getEndereco());
		stmt.executeUpdate();	
		
		// fechar a coxão (passo 4)
		stmt.close();
		con.close();
		
		
	}
	
	// Fim CRUD create ===============

}
