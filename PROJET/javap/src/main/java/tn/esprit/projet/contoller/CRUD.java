package tn.esprit.projet.contoller;
import java.sql.SQLException;
import java.util.List;

public interface CRUD <T>
{
    void insertone(T t) throws SQLException;

    void updateone(T t)  throws SQLException;

    void deletetone(T t)  throws SQLException;


    List<T>selectall()  throws SQLException;
}
