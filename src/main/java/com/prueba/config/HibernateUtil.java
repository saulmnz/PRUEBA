package com.prueba.config;

import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

// CLASE DE UTILIDAD PARA GESTIONAR LA CONEXIÓN CON HIBERNATE
// CREAMOS UNA ÚNICA SESSIONFACTORY QUE SE REUTILIZA EN TODA LA APLICACIÓN
public class HibernateUtil {

    // SESSIONFACTORY ÚNICA PARA TODA LA APLICACIÓN (DECLARADA COMO FINAL PARA QUE NO CAMBIE)
    private static final SessionFactory sessionFactory = buildSessionFactory();

    // MÉTODO QUE CONSTRUYE LA SESSIONFACTORY USANDO LA CONFIGURACIÓN DE hibernate.cfg.xml
    private static SessionFactory buildSessionFactory() {
        try {
            // LEEMOS LA CONFIGURACIÓN DE hibernate.cfg.xml
            // OBTENEMOS LA INSTANCIA DE CONFIGURATION Y CARGAMOS EL FICHERO POR DEFECTO
            return new Configuration().configure().buildSessionFactory();
        } catch (Throwable ex) {
            // SI SE PRODUCE UN ERROR, MOSTRAMOS DETALLE Y LANZAMOS UNA EXCEPCIÓN
            System.err.println("ERROR AL CREAR SESSIONFACTORY: " + ex);
            throw new ExceptionInInitializerError(ex);
        }
    }

    // MÉTODO QUE DEVUELVE LA SESSIONFACTORY ÚNICA
    public static SessionFactory getSessionFactory() {
        // DEVOLVEMOS LA INSTANCIA YA CREADA (ES THREAD-SAFE)
        return sessionFactory;
    }

    // MÉTODO QUE CIERRA LA SESSIONFACTORY AL FINALIZAR LA APLICACIÓN
    public static void shutdown() {
        // CERRAMOS LA CONEXIÓN CON LA BASE DE DATOS PARA LIBERAR RECURSOS
        getSessionFactory().close();
    }
}