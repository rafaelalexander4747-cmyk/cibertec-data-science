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

public class frmReparto extends JFrame implements ActionListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JLabel lblDinero;
	private JLabel lblResultado;
	private JTextField txtDinero;
	private JTextArea txtResultado;
	private JButton btnCalcular;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					frmReparto frame = new frmReparto();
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
	public frmReparto() {
		setTitle("Reparto de Dinero");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 652, 463);
		contentPane = new JPanel();
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);
		
		lblDinero = new JLabel("Dinero");
		lblDinero.setFont(new Font("Arial Black", Font.BOLD, 12));
		lblDinero.setBounds(54, 61, 68, 26);
		contentPane.add(lblDinero);
		
		lblResultado = new JLabel("Resultado");
		lblResultado.setFont(new Font("Arial Black", Font.BOLD, 12));
		lblResultado.setBounds(54, 176, 75, 26);
		contentPane.add(lblResultado);
		
		txtDinero = new JTextField();
		txtDinero.setBounds(149, 66, 104, 26);
		contentPane.add(txtDinero);
		txtDinero.setColumns(10);
		
		txtResultado = new JTextArea();
		txtResultado.setBounds(139, 184, 276, 232);
		contentPane.add(txtResultado);
		
		btnCalcular = new JButton("Calcular");
		btnCalcular.addActionListener(this);
		btnCalcular.setFont(new Font("Arial Black", Font.BOLD, 12));
		btnCalcular.setBounds(471, 65, 109, 34);
		contentPane.add(btnCalcular);

	}

	public void actionPerformed(ActionEvent e) {
		if (e.getSource() == btnCalcular) {
			actionPerformedBtnCalcular(e);
		}
	}
	protected void actionPerformedBtnCalcular(ActionEvent e) {
		//1.declaracion
		double DI,TA,JO,CA,DAN,DAV;
		
		//2.entrada, donde convertimos a tipo Double el getText() de txtDinero
		DI = Double.parseDouble(txtDinero.getText());
		
		//3.calculos
		
		DAN = DI*0.25;
		JO  = DI*0.27;
		CA  = (JO+DAN)*0.23;
		TA  = JO*0.85;
		DAV = DI-(DAN+JO+CA+TA);
		
		//4.SALIDA
		txtResultado.setText("REPARTO");
		txtResultado.append("\nDaniel recibe: S/. :"+String.format("%.2f",DAN));
		txtResultado.append("\nJosue recibe:  S/. :"+String.format("%.2f",JO));
		txtResultado.append("\nCaleb recibe:  S/. :"+String.format("%.2f",CA));
		txtResultado.append("\nTamar recibe:  S/. :"+String.format("%.2f",TA));
		txtResultado.append("\nDavid recibe:  S/. :"+String.format("%.2f",DAV));
		
	}
}
