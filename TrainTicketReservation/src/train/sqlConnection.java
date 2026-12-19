package train;

import java.sql.Connection;
import java.sql.DriverManager;

import javax.swing.JOptionPane;

public class sqlConnection {
	static Connection con = null;

	public static Connection connectorDB() {
		String url = System.getenv().getOrDefault(
				"DB_URL", "jdbc:sqlite:src/Data.db");
		String username = System.getenv().getOrDefault("DB_USERNAME", "");
		String password = System.getenv().getOrDefault("DB_PASSWORD", "");

		try {
			if (url.startsWith("jdbc:sqlite:")) {
				Class.forName("org.sqlite.JDBC");
				con = DriverManager.getConnection(url);
			} else {
				con = DriverManager.getConnection(url, username, password);
			}
			return con;
		} catch (Exception e) {
			JOptionPane.showMessageDialog(null,
					"Could not connect to the database:\n" + e.getMessage(),
					"Database Error", JOptionPane.ERROR_MESSAGE);
			return null;
		}
	}
	
	
	
	public static void main(String args[]) {
		connectorDB();
	}
}
