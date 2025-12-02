package bd;

import java.sql.*;

public class OutilsJDBC {

	private Connection connexion;

	public void openConnection(String url, String user, String password) {
		try {
			Class.forName("com.mysql.cj.jdbc.Driver");
			connexion = DriverManager.getConnection(url, user, password);
			System.out.println("Connexion MySQL ouverte");
		} catch (ClassNotFoundException e) {
			System.out.println("Driver MySQL introuvable !");
		} catch (SQLException e) {
			System.out.println("Impossible de se connecter : " + e.getMessage());
		}
	}

	public void closeConnection() {
		try {
			if (connexion != null) {
				connexion.close();
				System.out.println("Connexion fermée");
			}
		} catch (SQLException e) {
			System.out.println("Erreur lors de la fermeture : " + e.getMessage());
		}
	}

	public ResultSet executeQuery(String req) throws SQLException {
		Statement st = connexion.createStatement();
		return st.executeQuery(req);
	}

	public Connection getConnection() {
		return connexion;
	}
}
