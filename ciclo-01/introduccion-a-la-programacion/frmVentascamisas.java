package forms;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import javax.swing.JLabel;
import java.awt.Font;
import javax.swing.JTextField;
import javax.swing.JTextArea;
import javax.swing.JButton;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;

public class frmVentascamisas extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblPrecio;
	private JLabel lblCantidad;
	private JLabel lblResultado;
	private JTextField txtPrecio;
	private JTextField txtCantidad;
	private JTextArea txtResultado;
	private JButton btnCalcular;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					frmVentascamisas frame = new frmVentascamisas();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	/**
	 * Create the frame.
	 */
	public frmVentascamisas() {
		setTitle("VENTAS DE CAMISAS");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 681, 492);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lblPrecio = new JLabel("Precio");
		lblPrecio.setFont(new Font("Arial Black", Font.BOLD, 12));
		lblPrecio.setBounds(28, 43, 55, 18);
		contentPane.add(lblPrecio);
		
		lblCantidad = new JLabel("Cantidad");
		lblCantidad.setFont(new Font("Arial Black", Font.BOLD, 12));
		lblCantidad.setBounds(28, 130, 85, 18);
		contentPane.add(lblCantidad);
		
		lblResultado = new JLabel("Resultado");
		lblResultado.setFont(new Font("Arial Black", Font.BOLD, 12));
		lblResultado.setBounds(28, 219, 85, 18);
		contentPane.add(lblResultado);
		
		txtPrecio = new JTextField();
		txtPrecio.setColumns(10);
		txtPrecio.setBounds(115, 44, 119, 29);
		contentPane.add(txtPrecio);
		
		txtCantidad = new JTextField();
		txtCantidad.setColumns(10);
		txtCantidad.setBounds(118, 131, 116, 29);
		contentPane.add(txtCantidad);
		
		txtResultado = new JTextArea();
		txtResultado.setBounds(109, 223, 270, 165);
		contentPane.add(txtResultado);
		
		btnCalcular = new JButton("Calcular");
		btnCalcular.addActionListener(this);
		btnCalcular.setFont(new Font("Arial Black", Font.BOLD, 12));
		btnCalcular.setBounds(371, 43, 148, 30);
		contentPane.add(btnCalcular);

	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnCalcular) {
			actionPerformedBtnCalcular(e);
		}
	}
	protected void actionPerformedBtnCalcular(ActionEvent e) {
		//1.declaracion
		double ic,precio,d1,d2,dt,ip;
		int cantidad;
		
		//2.entrada
		cantidad = Integer.parseInt(txtCantidad.getText());
		precio   = Double.parseDouble(txtPrecio.getText());
		
		//3.calculos
		ic = precio*cantidad;
		d1 = 0.07*ic;
		d2 = 0.07*(ic-d1);//el 7% de lo que queda restar ic y d1
		dt = d1+d2;
		ip = ic-dt;
		
		//salida
		txtResultado.setText("VENTA DE CAMISAS:");
		txtResultado.append("\nPrecio total :" + String.format("%.2f",ic));
		txtResultado.append("\nEl primer descuento es :" + String.format("%.2f",d1));
		txtResultado.append("\nEl segundo desuento es :" + String.format("%.2f",d2));
		txtResultado.append("\nEl total descuento es  :" + String.format("%.2f",dt));
		txtResultado.append("\nEl importe a pagar es  :" + String.format("%.2f",ip));
		
	}
}
