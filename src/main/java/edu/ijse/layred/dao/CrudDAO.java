package edu.ijse.layred.dao;

import java.sql.SQLException;
import java.util.ArrayList;

public interface CrudDAO<T> extends SuperDAO{
    boolean save(T entity)throws ClassNotFoundException, SQLException;
    boolean update(T entity)throws ClassNotFoundException,SQLException;
    boolean delete(int id)throws ClassNotFoundException,SQLException;
    T findById(int id)throws ClassNotFoundException,SQLException;
    ArrayList<T> getAll()throws ClassNotFoundException,SQLException;
}
