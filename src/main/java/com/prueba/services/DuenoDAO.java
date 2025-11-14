package com.prueba.services;

import com.prueba.config.HibernateUtil;
import com.prueba.model.Dueno;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.List;

public class DuenoDAO {

    public void insertar(Dueno dueno) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(dueno);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public List<Dueno> listarTodos() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Dueno> query = session.createQuery("From Dueno", Dueno.class);
            return query.list();
        }
    }

    public void actualizar(Dueno dueno) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(dueno);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public void eliminarTodos() {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            // ✅ Corregido: "Dueno" (nombre de la clase Java)
            Query query = session.createQuery("delete from Dueno");
            query.executeUpdate();
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public void eliminarPorIdConQuery(Integer id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            // ✅ Corregido: "Dueno"
            String hql = "Delete from Dueno where id = :id";
            Query query = session.createQuery(hql);
            query.setParameter("id", id);
            query.executeUpdate();
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public void insertarConQuery(Dueno dueno) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            String sql = "insert into Dueño (Nombre,Telefono,Ciudad) values (:nombre,:telefono,:ciudad)";
            Query query = session.createNativeQuery(sql);
            query.setParameter("nombre", dueno.getNombre());
            query.setParameter("telefono", dueno.getTelefono());
            query.setParameter("ciudad", dueno.getCiudad());
            query.executeUpdate();
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }
}