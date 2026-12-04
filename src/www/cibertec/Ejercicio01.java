package www.cibertec;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JTextField;
import javax.swing.JButton;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class Ejercicio01 implements ActionListener {

	private JFrame frmTienda;
	private JLabel lblNewLabel;
	private JLabel lblNewLabel_1;
	private JTextField txtPrecio;
	private JTextField txtCantidad;
	private JButton btnProcesar;
	private JButton btnBorrar;
	private JScrollPane scrollPane;
	private JTextArea textArea;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					Ejercicio01 window = new Ejercicio01();
					window.frmTienda.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ejercicio01() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmTienda = new JFrame();
		frmTienda.setTitle("Tienda");
		frmTienda.setBounds(100, 100, 450, 300);
		frmTienda.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmTienda.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Precio");
		lblNewLabel.setBounds(27, 11, 46, 14);
		frmTienda.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Cantidad");
		lblNewLabel_1.setBounds(27, 41, 60, 14);
		frmTienda.getContentPane().add(lblNewLabel_1);
		
		txtPrecio = new JTextField();
		txtPrecio.setBounds(83, 8, 93, 20);
		frmTienda.getContentPane().add(txtPrecio);
		txtPrecio.setColumns(10);
		
		txtCantidad = new JTextField();
		txtCantidad.setBounds(83, 38, 93, 20);
		frmTienda.getContentPane().add(txtCantidad);
		txtCantidad.setColumns(10);
		
		btnProcesar = new JButton("Procesar");
		btnProcesar.addActionListener(this);
		btnProcesar.setBounds(311, 7, 89, 23);
		frmTienda.getContentPane().add(btnProcesar);
		
		btnBorrar = new JButton("Limpiar1");
		btnBorrar.addActionListener(this);
		btnBorrar.setBounds(311, 37, 89, 23);
		frmTienda.getContentPane().add(btnBorrar);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 70, 414, 180);
		frmTienda.getContentPane().add(scrollPane);
		
		textArea = new JTextArea();
		scrollPane.setViewportView(textArea);
	}
	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnBorrar) {
			do_btnBorrar_actionPerformed(e);
		}
		if (e.getSource() == btnProcesar) {
			do_btnProcesar_actionPerformed(e);
		}
	}
	
	protected void do_btnProcesar_actionPerformed(ActionEvent e) {
		
		// Declaracion de variables
		double precio, importeCompra, importeDescuento, importePagar;
		int cantidad;
		
		// Entrada de datos
		precio = Double.parseDouble(txtPrecio.getText()); 
		cantidad = Integer.parseInt(txtCantidad.getText());
		
		// Proceso de calculo
		importeCompra = precio * cantidad;
		
		if(cantidad > 12) {
			importeDescuento = importeCompra * 0.10;
		} else {
			importeDescuento = 0;
		}
		
		importePagar = importeCompra - importeDescuento;
		
		// Salida de resultados
		
		textArea.setText("SALIDA DE RESULTADO\n\n");
		textArea.append("Importe de compra : " + importeCompra + "\n");
		textArea.append("Importe de descuento : " + importeDescuento + "\n");
		textArea.append("Importe a pagar : " + importePagar);
	}
	protected void do_btnBorrar_actionPerformed(ActionEvent e) {
		txtPrecio.setText("");
		txtCantidad.setText("");
		textArea.setText("");
		txtPrecio.requestFocus();
	}
}
