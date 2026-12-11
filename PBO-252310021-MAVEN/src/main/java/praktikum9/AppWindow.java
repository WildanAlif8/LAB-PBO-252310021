package praktikum9;

import java.awt.Color;
import java.awt.EventQueue;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.EmptyBorder;

public class AppWindow extends JFrame implements KeyListener {

	private static final long serialVersionUID = 1L;
	private JPanel contentPane;
	private JTextField usernameField;
	private JPasswordField passwordField;

	private static final String DB_URL = "jdbc:postgresql://localhost:5433/postgres";
	private static final String DB_USER = "postgres";
	private static final String DB_PASS = "password123";

	public static void main(String[] args) {
		EventQueue.invokeLater(new Runnable() {
			public void run() {
				try {
					AppWindow frame = new AppWindow();
					frame.setVisible(true);
				} catch (Exception e) {
					e.printStackTrace();
				}
			}
		});
	}

	public AppWindow() {
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setBounds(100, 100, 538, 342);
		contentPane = new JPanel();
		contentPane.setBackground(new Color(128, 255, 255));
		contentPane.setBorder(new EmptyBorder(5, 5, 5, 5));
		setContentPane(contentPane);
		contentPane.setLayout(null);

		JLabel labelUsername = new JLabel("Username");
		labelUsername.setBounds(25, 21, 81, 13);
		contentPane.add(labelUsername);

		usernameField = new JTextField();
		usernameField.setBounds(116, 18, 96, 18);
		contentPane.add(usernameField);
		usernameField.setColumns(10);

		JLabel lblNewLabel_1 = new JLabel("Password");
		lblNewLabel_1.setBounds(26, 47, 80, 12);
		contentPane.add(lblNewLabel_1);

		passwordField = new JPasswordField();
		passwordField.setBounds(116, 44, 96, 18);
		contentPane.add(passwordField);

		JButton loginButton = new JButton("Login");
		loginButton.addActionListener(new ActionListener() {
			public void actionPerformed(ActionEvent arg0) {
				handleLogin();
			}
		});
		loginButton.setBounds(25, 79, 96, 20);
		contentPane.add(loginButton);

		usernameField.addKeyListener(this);
		passwordField.addKeyListener(this);
	}

	private void handleLogin() {
		String inputUser = usernameField.getText();
		String inputPass = new String(passwordField.getPassword());

		String query = "SELECT * FROM users WHERE username = ? AND password = ?";

		try (Connection conn = DriverManager.getConnection(DB_URL, DB_USER, DB_PASS);
			 PreparedStatement stmt = conn.prepareStatement(query)) {

			stmt.setString(1, inputUser);
			stmt.setString(2, inputPass);

			try (ResultSet rs = stmt.executeQuery()) {
				if (rs.next()) {
					JOptionPane.showMessageDialog(contentPane, "Login successful");
					JFrame dashboard = new JFrame("Dashboard");
					dashboard.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
					dashboard.setBounds(100, 100, 538, 342);
					dashboard.setVisible(true);
					this.dispose();
				} else {
					JOptionPane.showMessageDialog(contentPane, "Invalid credentials");
				}
			}
		} catch (SQLException e) {
			JOptionPane.showMessageDialog(contentPane, "Error koneksi database: " + e.getMessage());
			e.printStackTrace();
		}
	}

	@Override
	public void keyTyped(KeyEvent e) {
	}

	@Override
	public void keyPressed(KeyEvent e) {
		if (e.getKeyCode() == KeyEvent.VK_ENTER) {
			handleLogin();
		}
	}

	@Override
	public void keyReleased(KeyEvent e) {
	}
}
