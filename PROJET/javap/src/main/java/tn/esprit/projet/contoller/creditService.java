package tn.esprit.projet.contoller;

import tn.esprit.projet.models.credit;
import tn.esprit.projet.utils.myDBconnexion;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class creditService implements CRUD<credit> {

    private Connection cnx;

    public creditService() {
        // Récupération de l'unique instance de connexion (Singleton)
        cnx = myDBconnexion.getInstance().getCnx();
    }

    @Override
    public void insertone(credit c) throws SQLException {
        // 1. La requête avec des '?' (plus d'erreurs de guillemets !)
        // Vérifie juste que les noms des colonnes ci-dessous sont les mêmes que dans phpMyAdmin
        String req = "INSERT INTO `credit` (`project_id`, `borrower_id`, `investisseur_id`, `montant`, `devise`, `taux`, `duree`, `description`, `status`, `contrat_id`, `date_demande`, `date_contrat`) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement pst = cnx.prepareStatement(req);

        // 2. On remplit les '?' avec les données du modèle
        pst.setInt(1, c.getProject_id());
        pst.setInt(2, c.getBorrower_id());
        pst.setInt(3, c.getInvestisseur_id());
        pst.setDouble(4, c.getMontant());
        pst.setString(5, c.getDevise());
        pst.setDouble(6, c.getTaux());
        pst.setInt(7, c.getDuree());
        pst.setString(8, c.getDescription());
        pst.setString(9, c.getStatus());
        pst.setString(10, c.getContrat_id());
        pst.setTimestamp(11, c.getDate_demande());
        pst.setTimestamp(12, c.getDate_contrat());

        // 3. Exécution
        pst.executeUpdate();
        pst.close();
        System.out.println("Succès : Le crédit a été ajouté !");
    }

    @Override
    public void updateone(credit credit) throws SQLException {
        // 1. La requête avec des paramètres dynamiques '?'
        // Note : J'utilise `id` ici car c'est le nom dans ton modèle Java
        String req = "UPDATE `credit` SET `project_id` = ?, `montant` = ?, `status` = ? WHERE `id_credit` = ?";

        // 2. Préparation du statement
        PreparedStatement pst = cnx.prepareStatement(req);

        // 3. Injection des valeurs (L'ordre des ? doit être respecté)
        pst.setInt(1, credit.getProject_id());      // 1er '?'
        pst.setDouble(2, credit.getMontant());      // 2ème '?'
        pst.setString(3, credit.getStatus());       // 3ème '?'
        pst.setInt(4, credit.getId());              // 4ème '?' (le WHERE)

        // 4. Exécution
        pst.executeUpdate();

        // 5. Fermeture
        pst.close();

        System.out.println("Crédit mis à jour avec succès (Statement dynamique) !");
    }

    @Override
    public void deletetone(credit credit) throws SQLException {
        // Notez l'utilisation de id_credit pour correspondre à votre base
        String req = "DELETE FROM credit WHERE id_credit = " + credit.getId();
        Statement st = cnx.createStatement();
        st.executeUpdate(req);
        st.close();
        System.out.println("Crédit supprimé !");
    }

    @Override
    public List<credit> selectall() throws SQLException {
        List<credit> credits = new ArrayList<>();
        String req = "SELECT * FROM `credit`";
        Statement st = cnx.createStatement();
        ResultSet rs = st.executeQuery(req);

        while (rs.next()) {
            credit c = new credit();
            // On utilise les noms des colonnes de la DB et les setters du modèle
            c.setId(rs.getInt("id_credit"));
            c.setProject_id(rs.getInt("project_id"));
            c.setBorrower_id(rs.getInt("borrower_id"));
            c.setInvestisseur_id(rs.getInt("investisseur_id"));
            c.setMontant(rs.getDouble("montant"));
            c.setDevise(rs.getString("devise"));
            c.setTaux(rs.getDouble("taux"));
            c.setDuree(rs.getInt("duree"));
            c.setDescription(rs.getString("description"));
            c.setStatus(rs.getString("status"));
            c.setContrat_id(rs.getString("contrat_id"));
            c.setDate_demande(rs.getTimestamp("date_demande"));
            c.setDate_contrat(rs.getTimestamp("date_contrat"));

            credits.add(c);
        }
        rs.close();
        st.close();
        return credits;
    }
}