package tn.esprit.projet.utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class myDBconnexion {
    private static final String USERNAME = "root";
    private static final String PASSWORD = "";
    private static final String URL = "jdbc:mysql://localhost:3306/fintech";

    private Connection cnx;
    private static myDBconnexion instance;

    private myDBconnexion() {
        try {
            cnx = DriverManager.getConnection(URL, USERNAME, PASSWORD);
            System.out.println("cnx done");
        } catch (SQLException e) {
            System.err.println(e.getMessage());
        }

    }

    public Connection getCnx() {
        return cnx;
    }

    public static myDBconnexion getInstance() {
        if (instance == null) {
            instance = new myDBconnexion();
        }

            return instance;


    }}




