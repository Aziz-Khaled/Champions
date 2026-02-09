package tn.esprit.projet.contoller;

import tn.esprit.projet.models.projet;
import tn.esprit.projet.utils.myDBconnexion;
import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class projetService implements CRUD<projet> {
    private Connection cnx;

    public projetService() {
        // Récupération de l'unique instance de connexion (Singleton)
        cnx = myDBconnexion.getInstance().getCnx();
    }

    @Override
    public void insertone(projet p) throws SQLException {
        // L'id_project est généralement en Auto-Increment, donc on ne l'insère pas
        String req = "INSERT INTO `projet` (`owner_id`, `title`, `description`, `status`, `target_amount`, `start_date`, `end_date`) VALUES (?, ?, ?, ?, ?, ?, ?)";

        PreparedStatement pst = cnx.prepareStatement(req);
        pst.setInt(1, p.getOwner_id());
        pst.setString(2, p.getTitle());
        pst.setString(3, p.getDescription());
        pst.setString(4, p.getStatus());
        pst.setFloat(5, p.getTarget_amount());
        pst.setTimestamp(6, p.getStart_date());
        pst.setTimestamp(7, p.getEnd_date());

        pst.executeUpdate();
        pst.close();
        System.out.println("Projet inséré avec succès !");
    }

    @Override
    public void updateone(projet p) throws SQLException {
        String req = "UPDATE `projet` SET `owner_id`=?, `title`=?, `description`=?, `status`=?, `target_amount`=?, `start_date`=?, `end_date`=? WHERE `id_project`=?";

        PreparedStatement pst = cnx.prepareStatement(req);
        pst.setInt(1, p.getOwner_id());
        pst.setString(2, p.getTitle());
        pst.setString(3, p.getDescription());
        pst.setString(4, p.getStatus());
        pst.setFloat(5, p.getTarget_amount());
        pst.setTimestamp(6, p.getStart_date());
        pst.setTimestamp(7, p.getEnd_date());
        pst.setInt(8, p.getId_project());

        pst.executeUpdate();
        pst.close();
        System.out.println("Projet mis à jour avec succès !");
    }

    @Override
    public void deletetone(projet p) throws SQLException {
        String req = "DELETE FROM `projet` WHERE `id_project` = ?";

        PreparedStatement pst = cnx.prepareStatement(req);
        pst.setInt(1, p.getId_project());

        pst.executeUpdate();
        pst.close();
        System.out.println("Projet supprimé !");
    }

    @Override
    public List<projet> selectall() throws SQLException {
        List<projet> listeProjets = new ArrayList<>();
        String req = "SELECT * FROM `projet`";

        Statement st = cnx.createStatement();
        ResultSet rs = st.executeQuery(req);

        while (rs.next()) {
            projet p = new projet();
            // Attention : Vérifie bien que les noms entre guillemets sont identiques à ta table phpMyAdmin
            p.setId_project(rs.getInt("id_project"));
            p.setOwner_id(rs.getInt("owner_id"));
            p.setTitle(rs.getString("title"));
            p.setDescription(rs.getString("description"));
            p.setStatus(rs.getString("status"));
            p.setTarget_amount(rs.getFloat("target_amount"));
            p.setStart_date(rs.getTimestamp("start_date"));
            p.setEnd_date(rs.getTimestamp("end_date"));

            listeProjets.add(p);
        }

        rs.close();
        st.close();
        return listeProjets;
    }
}