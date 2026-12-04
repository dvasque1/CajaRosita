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

public class Ejercicio02 implements ActionListener {

	private JFrame frmTramos;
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
					Ejercicio02 window = new Ejercicio02();
					window.frmTramos.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Ejercicio02() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmTramos = new JFrame();
		frmTramos.setTitle("Tramos");
		frmTramos.setBounds(100, 100, 383, 300);
		frmTramos.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmTramos.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Precio");
		lblNewLabel.setBounds(25, 11, 46, 14);
		frmTramos.getContentPane().add(lblNewLabel);
		
		lblNewLabel_1 = new JLabel("Cantidad");
		lblNewLabel_1.setBounds(25, 36, 57, 14);
		frmTramos.getContentPane().add(lblNewLabel_1);
		
		txtPrecio = new JTextField();
		txtPrecio.setBounds(81, 8, 97, 20);
		frmTramos.getContentPane().add(txtPrecio);
		txtPrecio.setColumns(10);
		
		txtCantidad = new JTextField();
		txtCantidad.setBounds(81, 33, 97, 20);
		frmTramos.getContentPane().add(txtCantidad);
		txtCantidad.setColumns(10);
		
		btnProcesar = new JButton("Procesar");
		btnProcesar.addActionListener(this);
		btnProcesar.setBounds(271, 7, 89, 23);
		frmTramos.getContentPane().add(btnProcesar);
		
		btnBorrar = new JButton("Borrar");
		btnBorrar.addActionListener(this);
		btnBorrar.setBounds(271, 36, 89, 23);
		frmTramos.getContentPane().add(btnBorrar);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 73, 350, 177);
		frmTramos.getContentPane().add(scrollPane);
		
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
				
			if (importeCompra >=500) {
				importeDescuento = importeCompra *0.12;
			} else if(importeCompra >=100 && importeCompra < 500) {
				importeDescuento = importeCompra * 0.05;
			} else {
				importeDescuento = 0;
			}
			
			importePagar = importeCompra - importeDescuento;
							
		// Salida de resultados
			textArea.setText("SALIDA DE RESULTADOS \n\n");
			textArea.append("El importe de compra es " + importeCompra + "\n");
			textArea.append("El importe de descuento es " + importeDescuento + "\n");
			textArea.append("El importe a pagar es " + importePagar);	
	}
	protected void do_btnBorrar_actionPerformed(ActionEvent e) {
		txtPrecio.setText("");
		txtCantidad.setText("");
		textArea.setText("");
		txtPrecio.requestFocus();
	}
}
