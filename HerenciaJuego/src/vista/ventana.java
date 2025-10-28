package vista;

import java.awt.EventQueue;

import javax.swing.JFrame;
import javax.swing.JPanel;
import javax.swing.border.EmptyBorder;
import java.awt.GridLayout;
import java.awt.BorderLayout;
import java.awt.Dimension;
import javax.swing.JButton;
import java.awt.Font;
import java.awt.GridBagLayout;
import java.awt.GridBagConstraints;
import javax.swing.JList;
import javax.swing.JTextPane;
import java.awt.Insets;
import javax.swing.JLabel;
import javax.swing.JTextField;
import java.awt.FlowLayout;
import javax.swing.UIManager;
import javax.swing.border.BevelBorder;
import javax.swing.BoxLayout;
import net.miginfocom.swing.MigLayout;
import java.awt.CardLayout;
import com.jgoodies.forms.layout.FormLayout;
import com.jgoodies.forms.layout.ColumnSpec;
import com.jgoodies.forms.layout.FormSpecs;
import com.jgoodies.forms.layout.RowSpec;
import javax.swing.JRadioButton;

public class ventana extends JFrame {

	private static final long serialVersionUID = 1L;
	private JPanel PrincipaAbajo;
	private JPanel PanelPadre;
	private JPanel panelText1;
	private JPanel panelTexto2;
	private JPanel panelMover;
	private JPanel panelcrear;
	private JPanel panelNombre;
	private JPanel panelBotonA;
	private JPanel panelxy;
	private JButton btnAtacar;
	private JPanel panel_x;
	private JPanel panel_Y;
	private JPanel panel_7;
	private JPanel panel_3;
	private JPanel panel_4;
	private JLabel X;
	private JTextField textField;
	private JPanel panel_5;
	private JPanel panel_8;
	private JLabel lblNewLabel;
	private JTextField textField_1;
	private JButton btnMover;
	private JPanel panel_6;
	private JPanel panel;
	private JPanel panel_9;
	private JPanel panel_11;
	private JPanel panel_12;
	private JLabel lblNewLabel_1;
	private JLabel lblNewLabel_2;
	private JLabel lblNewLabel_3;
	private JTextField textField_2;
	private JTextField textField_3;
	private JPanel panel_13;
	private JTextField textField_4;
	private JPanel panelPersonaje;
	private JPanel panelmago;
	private JPanel panelCaballero;
	private JPanel panelcreado_1;
	private JPanel panel_10;
	private JButton btnCrearp_1;
	private JPanel panel_14;
	private JButton btnEliminar_1;
	private JPanel panelGuerrero;
	private JPanel panelArquero;
	private JRadioButton rdbtnMAgo;
	private JRadioButton rdbtnCaballero;
	private JRadioButton rdbtnGuerrero;
	private JRadioButton rdbtnArquero;
	private JList list_2;
	private JList list;
	private JTextPane textPane;

	/**
	 * Launch the application.
	 */
	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					ventana frame = new ventana();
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
	public ventana() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 1259, 765);
		
		this.PrincipaAbajo = new JPanel();
		this.PrincipaAbajo.setPreferredSize(new Dimension(100, 100));
		this.PrincipaAbajo.setSize(new Dimension(60, 60));
		getContentPane().add(this.PrincipaAbajo, BorderLayout.SOUTH);
		this.PrincipaAbajo.setLayout(new BorderLayout(0, 0));
		
		this.textPane = new JTextPane();
		this.PrincipaAbajo.add(this.textPane, BorderLayout.CENTER);
		
		this.PanelPadre = new JPanel();
		getContentPane().add(this.PanelPadre, BorderLayout.CENTER);
		this.PanelPadre.setLayout(new GridLayout(1, 0, 0, 0));
		
		this.panelText1 = new JPanel();
		this.PanelPadre.add(this.panelText1);
		this.panelText1.setLayout(new BorderLayout(0, 0));
		
		this.list_2 = new JList();
		this.panelText1.add(this.list_2, BorderLayout.CENTER);
		
		this.panelMover = new JPanel();
		this.PanelPadre.add(this.panelMover);
		this.panelMover.setLayout(new GridLayout(0, 1, 0, 0));
		
		this.panelBotonA = new JPanel();
		this.panelMover.add(this.panelBotonA);
		
		this.btnAtacar = new JButton("ATACAR");
		this.btnAtacar.setFont(new Font("Tahoma", Font.PLAIN, 30));
		this.panelBotonA.add(this.btnAtacar);
		
		this.panelxy = new JPanel();
		this.panelMover.add(this.panelxy);
		this.panelxy.setLayout(new GridLayout(0, 1, 0, 0));
		
		this.panel_x = new JPanel();
		this.panelxy.add(this.panel_x);
		this.panel_x.setLayout(new GridLayout(0, 2, 0, 0));
		
		this.panel_3 = new JPanel();
		this.panel_x.add(this.panel_3);
		GridBagLayout gbl_panel_3 = new GridBagLayout();
		gbl_panel_3.columnWidths = new int[]{0, 0, 0, 0};
		gbl_panel_3.rowHeights = new int[]{0, 0, 0};
		gbl_panel_3.columnWeights = new double[]{0.0, 0.0, 0.0, Double.MIN_VALUE};
		gbl_panel_3.rowWeights = new double[]{0.0, 0.0, Double.MIN_VALUE};
		this.panel_3.setLayout(gbl_panel_3);
		
		this.X = new JLabel("X");
		this.X.setFont(new Font("Tahoma", Font.PLAIN, 25));
		GridBagConstraints gbc_x = new GridBagConstraints();
		gbc_x.anchor = GridBagConstraints.EAST;
		gbc_x.gridx = 2;
		gbc_x.gridy = 1;
		this.panel_3.add(this.X, gbc_x);
		
		this.panel_4 = new JPanel();
		this.panel_x.add(this.panel_4);
		this.panel_4.setLayout(new BorderLayout(0, 0));
		
		this.textField = new JTextField();
		this.panel_4.add(this.textField);
		this.textField.setColumns(10);
		
		this.panel_Y = new JPanel();
		this.panelxy.add(this.panel_Y);
		this.panel_Y.setLayout(new GridLayout(1, 0, 0, 0));
		
		this.panel_5 = new JPanel();
		this.panel_Y.add(this.panel_5);
		GridBagLayout gbl_panel_5 = new GridBagLayout();
		gbl_panel_5.columnWidths = new int[]{155, 0};
		gbl_panel_5.rowHeights = new int[]{104, 0};
		gbl_panel_5.columnWeights = new double[]{0.0, Double.MIN_VALUE};
		gbl_panel_5.rowWeights = new double[]{0.0, Double.MIN_VALUE};
		this.panel_5.setLayout(gbl_panel_5);
		
		this.lblNewLabel = new JLabel("Y");
		this.lblNewLabel.setFont(new Font("Tahoma", Font.PLAIN, 25));
		GridBagConstraints gbc_lblNewLabel = new GridBagConstraints();
		gbc_lblNewLabel.gridx = 0;
		gbc_lblNewLabel.gridy = 0;
		this.panel_5.add(this.lblNewLabel, gbc_lblNewLabel);
		
		this.panel_8 = new JPanel();
		this.panel_Y.add(this.panel_8);
		this.panel_8.setLayout(new BorderLayout(0, 0));
		
		this.textField_1 = new JTextField();
		this.panel_8.add(this.textField_1);
		this.textField_1.setColumns(10);
		
		this.panel_7 = new JPanel();
		this.panelxy.add(this.panel_7);
		this.panel_7.setLayout(new FlowLayout(FlowLayout.CENTER, 5, 5));
		
		this.btnMover = new JButton("Mover");
		this.btnMover.setFont(new Font("Tahoma", Font.PLAIN, 25));
		this.panel_7.add(this.btnMover);
		
		this.panelTexto2 = new JPanel();
		this.PanelPadre.add(this.panelTexto2);
		this.panelTexto2.setLayout(new BorderLayout(0, 0));
		
		this.list = new JList();
		this.panelTexto2.add(this.list, BorderLayout.CENTER);
		
		this.panelcrear = new JPanel();
		this.PanelPadre.add(this.panelcrear);
		this.panelcrear.setLayout(new GridLayout(0, 1, 0, 0));
		
		this.panelNombre = new JPanel();
		this.panelcrear.add(this.panelNombre);
		this.panelNombre.setLayout(new GridLayout(0, 2, 0, 0));
		
		this.panel_6 = new JPanel();
		this.panelNombre.add(this.panel_6);
		
		this.lblNewLabel_1 = new JLabel("NOMBRE");
		this.lblNewLabel_1.setFont(new Font("Tahoma", Font.PLAIN, 20));
		this.panel_6.add(this.lblNewLabel_1);
		
		this.panel = new JPanel();
		this.panelNombre.add(this.panel);
		
		this.textField_2 = new JTextField();
		this.panel.add(this.textField_2);
		this.textField_2.setColumns(10);
		
		this.panel_9 = new JPanel();
		this.panelNombre.add(this.panel_9);
		
		this.lblNewLabel_2 = new JLabel("X:");
		this.lblNewLabel_2.setFont(new Font("Tahoma", Font.PLAIN, 20));
		this.panel_9.add(this.lblNewLabel_2);
		
		this.panel_11 = new JPanel();
		this.panelNombre.add(this.panel_11);
		
		this.textField_3 = new JTextField();
		this.panel_11.add(this.textField_3);
		this.textField_3.setColumns(10);
		
		this.panel_12 = new JPanel();
		this.panelNombre.add(this.panel_12);
		
		this.lblNewLabel_3 = new JLabel("Y:");
		this.lblNewLabel_3.setFont(new Font("Tahoma", Font.PLAIN, 20));
		this.panel_12.add(this.lblNewLabel_3);
		
		this.panel_13 = new JPanel();
		this.panelNombre.add(this.panel_13);
		
		this.textField_4 = new JTextField();
		this.panel_13.add(this.textField_4);
		this.textField_4.setColumns(10);
		
		this.panelPersonaje = new JPanel();
		this.panelcrear.add(this.panelPersonaje);
		this.panelPersonaje.setLayout(new GridLayout(0, 1, 0, 0));
		
		this.panelmago = new JPanel();
		this.panelPersonaje.add(this.panelmago);
		
		this.rdbtnMAgo = new JRadioButton("Mago");
		this.rdbtnMAgo.setFont(new Font("Tahoma", Font.PLAIN, 20));
		this.panelmago.add(this.rdbtnMAgo);
		
		this.panelCaballero = new JPanel();
		this.panelPersonaje.add(this.panelCaballero);
		
		this.rdbtnCaballero = new JRadioButton("Caballero");
		this.rdbtnCaballero.setFont(new Font("Tahoma", Font.PLAIN, 20));
		this.panelCaballero.add(this.rdbtnCaballero);
		
		this.panelGuerrero = new JPanel();
		this.panelPersonaje.add(this.panelGuerrero);
		
		this.rdbtnGuerrero = new JRadioButton("Guerrero");
		this.rdbtnGuerrero.setFont(new Font("Tahoma", Font.PLAIN, 20));
		this.panelGuerrero.add(this.rdbtnGuerrero);
		
		this.panelArquero = new JPanel();
		this.panelPersonaje.add(this.panelArquero);
		
		this.rdbtnArquero = new JRadioButton("Arquero");
		this.rdbtnArquero.setFont(new Font("Tahoma", Font.PLAIN, 20));
		this.panelArquero.add(this.rdbtnArquero);
		
		this.panelcreado_1 = new JPanel();
		this.panelcrear.add(this.panelcreado_1);
		this.panelcreado_1.setLayout(new GridLayout(0, 1, 0, 0));
		
		this.panel_10 = new JPanel();
		this.panelcreado_1.add(this.panel_10);
		
		this.btnCrearp_1 = new JButton("Crear Personaje");
		this.btnCrearp_1.setFont(new Font("Tahoma", Font.PLAIN, 25));
		this.panel_10.add(this.btnCrearp_1);
		
		this.panel_14 = new JPanel();
		this.panelcreado_1.add(this.panel_14);
		
		this.btnEliminar_1 = new JButton("Eliminar Personaje");
		this.btnEliminar_1.setFont(new Font("Tahoma", Font.PLAIN, 25));
		this.panel_14.add(this.btnEliminar_1);

	}

}
