package com.prueba.services;

import com.prueba.config.HibernateUtil;
import com.prueba.model.Mascota;
import org.hibernate.Query;
import org.hibernate.Session;
import org.hibernate.Transaction;

import java.util.Date;
import java.util.List;

public class MascotaDAO {

    public void insertar(Mascota mascota) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.save(mascota);
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public List<Mascota> listarTodos() {
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            Query<Mascota> query = session.createQuery("from Mascota", Mascota.class);
            return query.list();
        }
    }

    public void actualizar(Mascota mascota) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            session.update(mascota);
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
            Query query = session.createQuery("delete from Mascota");
            query.executeUpdate();
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public void insertarConQuery(Mascota mascota) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            String sql = "insert into Mascota (Nombre,Especie,Peso_kg,Fecha_nacimiento) values (:nombre,:especie,:peso_kg,:fecha_nacimiento)";
            Query query = session.createNativeQuery(sql);
            query.setParameter("nombre", mascota.getNombre());
            query.setParameter("especie", mascota.getEspecie());
            query.setParameter("peso_kg", mascota.getPeso());
            query.setParameter("fecha_nacimiento", mascota.getFechaNacimiento());
            query.executeUpdate();
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback();
            }
            e.printStackTrace();
        }
    }

    public void actualizarConquery(Integer id, String nuevoNombre, String nuevaEspecie, double nuevoPeso, Date nuevaFecha) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            String hql = "UPDATE Mascota SET Nombre = :nombre, Especie = :especie, Peso_kg = :peso_kg, Fecha_nacimiento = :fecha_nacimiento WHERE id = :id";
            Query query = session.createQuery(hql);
            query.setParameter("nombre", nuevoNombre);
            query.setParameter("especie", nuevaEspecie);
            query.setParameter("peso_kg", nuevoPeso);
            query.setParameter("fecha_nacimiento", nuevaFecha);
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

    public void eliminarConQuery(Integer id) {
        Transaction transaction = null;
        try (Session session = HibernateUtil.getSessionFactory().openSession()) {
            transaction = session.beginTransaction();
            // ✅ Ya usabas "Mascota", pero lo dejo claro
            String hql = "delete from Mascota where id = :id";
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

    public double sumarPesos() {
        double total = 0.0;
        List<Mascota> mascotas = this.listarTodos();
        for (int i = 0; i < mascotas.size(); i++) {
            Mascota m = mascotas.get(i);
            total += m.getPeso();
        }
        return total;
    }
}