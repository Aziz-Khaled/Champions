package tn.esprit.projet.test;

import tn.esprit.projet.contoller.projetService;
import tn.esprit.projet.models.projet;

import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.List;

public class Test {
    public static void main(String[] args) {
        // 1. Création de l'instance du service Projet
        projetService ps = new projetService();

        // 2. Préparation de la date actuelle
        Timestamp dateNow = new Timestamp(System.currentTimeMillis());

        try {
            System.out.println("--- DÉBUT DU TEST : INSERTION PROJET ---");

            // 3. Création d'un nouvel objet projet
            projet p = new projet();

            // IMPORTANT : L'owner_id doit exister dans ta table 'utilisateur'
            p.setOwner_id(1);

            p.setTitle(" Micro-crédit ");
            p.setDescription("Projet visant à financer des panneaux solaires pour agriculteurs.");
            p.setStatus("DRAFT");
            p.setTarget_amount(12500.50f);
            p.setStart_date(dateNow);

            // Date de fin (aujourd'hui + 30 jours)
            long trenteJoursEnMillis = 30L * 24 * 60 * 60 * 1000;
            p.setEnd_date(new Timestamp(System.currentTimeMillis() + trenteJoursEnMillis));

            // 4. Appel de la méthode d'insertion
            ps.insertone(p);

            System.out.println("Succès : Le projet a été ajouté avec succès dans la base de données !");

        } catch (SQLException e) {
            // Gestion des erreurs (Clé étrangère manquante, connexion perdue, etc.)
            System.err.println("Erreur lors de l'insertion du projet : " + e.getMessage());
            e.printStackTrace();
        }


        try {
            System.out.println("--- DÉBUT DU TEST : MODIFICATION PROJET ---");

            // 1. Récupérer la liste des projets pour en choisir un à modifier
            List<projet> maListe = ps.selectall();

            if (!maListe.isEmpty()) {
                // 2. On prend le dernier projet inséré (celui que tu viens de tester)
                projet projetAModifier = maListe.get(maListe.size() - 1);

                System.out.println("Projet trouvé ! ID: " + projetAModifier.getId_project());
                System.out.println("Ancien titre: " + projetAModifier.getTitle());

                // 3. On change quelques valeurs
                projetAModifier.setTitle("NOUVEAU TITRE");
                projetAModifier.setTarget_amount(99999.99f);
                projetAModifier.setStatus("CLOSED");

                // 4. Appel de la méthode de mise à jour
                ps.updateone(projetAModifier);

                System.out.println("Succès : Le projet a été mis à jour !");
            } else {
                System.out.println("Erreur : Aucun projet trouvé en base pour le test de modification.");
            }

        } catch (SQLException e) {
            System.err.println("Erreur lors de la modification : " + e.getMessage());
            e.printStackTrace();
    }
        try {
            System.out.println("--- DÉBUT DU TEST : SUPPRESSION PROJET ---");

            // 1. On récupère la liste pour choisir un projet à supprimer
            List<projet> liste = ps.selectall();

            if (!liste.isEmpty()) {
                // 2. On choisit le dernier projet de la liste
                projet projetASupprimer = liste.get(liste.size() - 1);
                int idAssure = projetASupprimer.getId_project();

                System.out.println("Tentative de suppression du projet ID : " + idAssure);

                // 3. Appel de la méthode de suppression
                ps.deletetone(projetASupprimer);

                System.out.println("Succès : Le projet avec l'ID " + idAssure + " a été supprimé !");

                // 4. Vérification optionnelle
                System.out.println("Nombre de projets restants : " + ps.selectall().size());
            } else {
                System.out.println("Action impossible : La table projet est vide.");
            }

        } catch (SQLException e) {
            System.err.println("Erreur lors de la suppression : " + e.getMessage());
            // Si tu as une erreur de Foreign Key ici, c'est qu'un Crédit est lié à ce Projet !
            e.printStackTrace();
}}}