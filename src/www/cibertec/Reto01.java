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

public class Reto01 implements ActionListener {

	private JFrame frmSueldo;
	private JLabel lblNewLabel;
	private JTextField txtHoras;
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
					Reto01 window = new Reto01();
					window.frmSueldo.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the application.
	 */
	public Reto01() {
		initialize();
	}

	/**
	 * Initialize the contents of the frame.
	 */
	private void initialize() {
		frmSueldo = new JFrame();
		frmSueldo.setTitle("Sueldo");
		frmSueldo.setBounds(100, 100, 367, 242);
		frmSueldo.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		frmSueldo.getContentPane().setLayout(null);
		
		lblNewLabel = new JLabel("Horas");
		lblNewLabel.setBounds(27, 11, 46, 14);
		frmSueldo.getContentPane().add(lblNewLabel);
		
		txtHoras = new JTextField();
		txtHoras.setBounds(72, 8, 93, 20);
		frmSueldo.getContentPane().add(txtHoras);
		txtHoras.setColumns(10);
		
		btnProcesar = new JButton("Procesar");
		btnProcesar.addActionListener(this);
		btnProcesar.setBounds(218, 7, 89, 23);
		frmSueldo.getContentPane().add(btnProcesar);
		
		btnBorrar = new JButton("Borrar");
		btnBorrar.addActionListener(this);
		btnBorrar.setBounds(218, 31, 89, 23);
		frmSueldo.getContentPane().add(btnBorrar);
		
		scrollPane = new JScrollPane();
		scrollPane.setBounds(10, 65, 331, 132);
		frmSueldo.getContentPane().add(scrollPane);
		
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
			int horas;
			double sueldo;
			
		// Entrada de datos
			horas = Integer.parseInt(txtHoras.getText());
			
		// Proceso de calculo
			if (horas <= 48) {
				sueldo = horas * 15;
			} else {
				sueldo = ((48 * 15) + (horas - 48) * 20);
			}
			
		// Salida de resultados
			textArea.setText("SUELDO A PAGAR :  \n");
			textArea.append("Sueldo : " + sueldo);
	}
	protected void do_btnBorrar_actionPerformed(ActionEvent e) {
		txtHoras.setText("");
		textArea.setText("");
		txtHoras.requestFocus();
	}
}
