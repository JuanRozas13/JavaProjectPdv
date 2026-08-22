package view;

import java.awt.Cursor;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.time.LocalDate;

import javax.swing.ImageIcon;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JTextField;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;

import controller.ClienteController;
import model.Cliente;


public class frmClientes extends JDialog {

	private static final long serialVersionUID = 1L;
	private JTextField txtNome;
	private JTextField txtFone;
	private JTextField txtEmail;
	private JTextField txtID;
	//instanciado objeto controller
	private ClienteController controller;
	private Cliente cliente;
	private JTextField txtDate;
	private JTextField txtSexo;
	private JTextField txtBairro;
	private JTextField txtEndereco;
	private final java.time.format.DateTimeFormatter formatoData = 
	        java.time.format.DateTimeFormatter.ofPattern("dd/MM/yyyy");
	

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					frmClientes dialog = new frmClientes();
					dialog.setDefaultCloseOperation(JDialog.DISPOSE_ON_CLOSE);
					dialog.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the dialog.
	 */
	public frmClientes() {
		setResizable(false);
		setTitle("Clientes");
		setBounds(100, 100, 640, 480);
		getContentPane().setLayout(null);
		
		//criar o objeto controller
		controller = new ClienteController();
		// criar um objeto cliente
		cliente = new Cliente();
		
		
		JLabel lblNome = new JLabel("Nome");
		lblNome.setBounds(52, 59, 46, 14);
		getContentPane().add(lblNome);
		
		JLabel lblFone = new JLabel("Fone");
		lblFone.setBounds(52, 186, 46, 14);
		getContentPane().add(lblFone);
		
		JLabel lblEmail = new JLabel("E-mail");
		lblEmail.setBounds(52, 234, 46, 14);
		getContentPane().add(lblEmail);
		
		txtNome = new JTextField();
		txtNome.setBounds(100, 56, 368, 20);
		getContentPane().add(txtNome);
		txtNome.setColumns(10);
		
		txtFone = new JTextField();
		txtFone.setColumns(10);
		txtFone.setBounds(100, 183, 184, 20);
		getContentPane().add(txtFone);
		
		txtEmail = new JTextField();
		txtEmail.setColumns(10);
		txtEmail.setBounds(100, 231, 368, 20);
		getContentPane().add(txtEmail);
		
		JButton btnAdd = new JButton("");
		btnAdd.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent e) {	
			try {
				// converte o texto do campo em LocalDate (usando o formato dd/MM/yyyy)
				LocalDate data_nascimento = LocalDate.parse(txtDate.getText(), formatoData);
				
				// CRUD create
				// transferir os dados da tela para o objeto
				cliente.setNome(txtNome.getText());
				cliente.setData_nascimento(data_nascimento);   // agora passa o LocalDate, não a String
				cliente.setSexo(txtSexo.getText());
				cliente.setFone(txtFone.getText());
				cliente.setEmail(txtEmail.getText());
				cliente.setBairro(txtBairro.getText());
				cliente.setEndereco(txtEndereco.getText());
				// enviar o objeto para o controller
				controller.adicionar(cliente);
				// Mensagem de confirmação
				JOptionPane.showMessageDialog(null, "Fornecedor adicionado com Sucesso!");
			} catch (java.time.format.DateTimeParseException dtpe) {
				JOptionPane.showMessageDialog(null, "Data inválida! Use o formato dd/MM/yyyy");
				txtDate.requestFocus();
			} catch (Exception e2) {
				System.out.println(e2);
			}
					
		}
		});
		btnAdd.setBorderPainted(false);
		btnAdd.setDefaultCapable(false);
		btnAdd.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnAdd.setContentAreaFilled(false);
		btnAdd.setIcon(new ImageIcon(frmClientes.class.getResource("/img/iconadd.png")));
		btnAdd.setBounds(88, 358, 64, 64);
		getContentPane().add(btnAdd);
		
		JButton btnEditar = new JButton("");
		btnEditar.setContentAreaFilled(false);
		btnEditar.setBorderPainted(false);
		btnEditar.setIcon(new ImageIcon(frmClientes.class.getResource("/img/iconedit.png")));
		btnEditar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnEditar.setBounds(220, 358, 64, 64);
		getContentPane().add(btnEditar);
		
		JButton btnExcluir = new JButton("");
		btnExcluir.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnExcluir.setIcon(new ImageIcon(frmClientes.class.getResource("/img/iconremov.png")));
		btnExcluir.setContentAreaFilled(false);
		btnExcluir.setBorderPainted(false);
		btnExcluir.setBounds(344, 358, 64, 64);
		getContentPane().add(btnExcluir);
		
		JButton btnRelario = new JButton("");
		btnRelario.setIcon(new ImageIcon(frmClientes.class.getResource("/img/iconbuscar.png")));
		btnRelario.setBorderPainted(false);
		btnRelario.setContentAreaFilled(false);
		btnRelario.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
		btnRelario.setBounds(474, 358, 64, 64);
		getContentPane().add(btnRelario);
		
		JLabel lblID = new JLabel("ID");
		lblID.setBounds(52, 15, 46, 14);
		getContentPane().add(lblID);
		
		txtID = new JTextField();
		txtID.setColumns(10);
		txtID.setBounds(100, 12, 92, 20);
		getContentPane().add(txtID);
		
		JButton btnBuscar = new JButton("Buscar");
		btnBuscar.setBounds(494, 55, 89, 23);
		getContentPane().add(btnBuscar);
		
		txtDate = new JTextField();
		txtDate.setText("dd/mm/yyyy");
		txtDate.setBounds(170, 98, 114, 21);
		getContentPane().add(txtDate);
		txtDate.setColumns(10);
		
		JLabel lblData = new JLabel("Data Nascimento");
		lblData.setBounds(52, 100, 124, 17);
		getContentPane().add(lblData);
		
		JLabel lblSexo = new JLabel("Sexo");
		lblSexo.setBounds(52, 141, 60, 17);
		getContentPane().add(lblSexo);
		
		txtSexo = new JTextField();
		txtSexo.setText("\"M\", \"F\", \"O\"");
		txtSexo.setBounds(100, 139, 114, 21);
		getContentPane().add(txtSexo);
		txtSexo.setColumns(10);
		
		JLabel lblBairro = new JLabel("Bairro");
		lblBairro.setBounds(52, 280, 60, 17);
		getContentPane().add(lblBairro);
		
		txtBairro = new JTextField();
		txtBairro.setBounds(100, 278, 368, 21);
		getContentPane().add(txtBairro);
		txtBairro.setColumns(10);
		
		JLabel lblEndereo = new JLabel("Endereço");
		lblEndereo.setBounds(52, 322, 60, 17);
		getContentPane().add(lblEndereo);
		
		txtEndereco = new JTextField();
		txtEndereco.setBounds(123, 320, 345, 21);
		getContentPane().add(txtEndereco);
		txtEndereco.setColumns(10);
		
		// iniciar centralizado
		setLocationRelativeTo(null);

	}// Fim do construtor
	
	
}
