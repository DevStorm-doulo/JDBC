package bd;

import java.sql.*;

public class FiltreNom {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/ta_base"; 
        String user = "root";
        String pass = "ton_password";

        OutilsJDBC outils = new OutilsJDBC();
        outils.openConnection(url, user, pass);

        String req = "SELECT prenom, nom FROM Individus WHERE nom='FONDA'";

        try {
            ResultSet res = outils.executeQuery(req);
            System.out.println("Résultat :");

            while (res.next()) {
                System.out.println(res.getString("prenom") + " " + res.getString("nom"));
            }

        } catch (SQLException e) {
            System.out.println("Erreur requête : " + e.getMessage());
        }

        outils.closeConnection();
    }
}
