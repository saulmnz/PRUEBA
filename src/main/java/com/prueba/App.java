package com.prueba;

import com.prueba.config.HibernateUtil;
import com.prueba.model.Dueno;
import com.prueba.model.Mascota;
import com.prueba.services.DuenoDAO;
import com.prueba.services.MascotaDAO;

import java.time.LocalDate;
import java.util.List;

public class App {
    public static void main(String[] args) {
        System.out.println("EXAMEN: REFUGIO DE ANIMALES");

        DuenoDAO duenoDAO = new DuenoDAO();
        MascotaDAO mascotaDAO = new MascotaDAO();

        // 1. INSERTAR 3 DUEÑOS
        System.out.println("\n1. INSERTANDO 3 DUEÑOS...");
        insertarTresDuenos(duenoDAO);

        // 2. INSERTAR 5 MASCOTAS
        System.out.println("\n2. INSERTANDO 5 MASCOTAS...");
        insertar5Mascotas(mascotaDAO);

        // 3. LISTAR TODOS LOS DUEÑOS
        System.out.println("\n3. LISTANDO DUEÑOS:");
        listarDuenos(duenoDAO);

        // 4. LISTAR TODAS LAS MASCOTAS
        System.out.println("\n4. LISTANDO MASCOTAS:");
        listarMascotas(mascotaDAO);

        // 5. ELIMINAR LA PRIMERA MASCOTA INSERTADA
        System.out.println("\n5. ELIMINANDO LA PRIMERA MASCOTA...");
        List<Mascota> lista = mascotaDAO.listarTodos();
        if (lista.size() > 0) {
            Mascota primera = lista.get(0);
            mascotaDAO.eliminarConQuery(primera.getId());
            System.out.println("✅ '" + primera.getNombre() + "' eliminada (ID: " + primera.getId() + ")");
        } else {
            System.out.println("No hay mascotas para eliminar");
        }
        listarMascotas(mascotaDAO);

        // 6. MODIFICAR LA SEGUNDA MASCOTA INSERTADA (Luna)
        System.out.println("\n6. MODIFICANDO LA MASCOTA 'Luna'...");
        List<Mascota> listaMascotas = mascotaDAO.listarTodos();
        boolean encontrada = false;
        for (int i = 0; i < listaMascotas.size(); i++) {
            Mascota m = listaMascotas.get(i);
            if (m.getNombre().equals("Luna")) {
                double pesoActual = m.getPeso();
                double nuevoPeso = pesoActual + 0.5;
                m.setPeso(nuevoPeso);
                mascotaDAO.actualizar(m);
                System.out.println("✅ 'Luna' modificada. Peso anterior: " + pesoActual + " → Nuevo peso: " + nuevoPeso);
                encontrada = true;
                break;
            }
        }
        if (!encontrada) {
            System.out.println("No se encontró a 'Luna'");
        }
        listarMascotas(mascotaDAO);

        // 7. ACTUALIZAR EL TELÉFONO DE CARLOS RUÍZ
        System.out.println("\n7. ACTUALIZANDO TELÉFONO DE CARLOS...");
        List<Dueno> listaDueno = duenoDAO.listarTodos();
        boolean encontrado = false;
        for (int z = 0; z < listaDueno.size(); z++) {
            Dueno d = listaDueno.get(z);
            if (d.getNombre().equals("Carlos Ruiz")) {
                d.setTelefono("699888777");
                duenoDAO.actualizar(d);
                System.out.println("✅ Teléfono de '" + d.getNombre() + "' actualizado");
                encontrado = true;
                break;
            }
        }
        if (!encontrado) {
            System.out.println("No se encontró a 'Carlos Ruiz'");
        }
        listarDuenos(duenoDAO);

        // 8. SUMAR EL PESO DE TODAS LAS MASCOTAS ACTUALES
        System.out.println("\n8. SUMANDO PESO TOTAL DE MASCOTAS...");
        double pesoTotal = mascotaDAO.sumarPesos();
        System.out.println("PESO TOTAL ACTUAL: " + pesoTotal + " kg");

        // 9. LISTAR MASCOTAS DESPUÉS DE LAS MODIFICACIONES
        System.out.println("\n9. LISTADO FINAL DE MASCOTAS:");
        listarMascotas(mascotaDAO);

        // 10. ELIMINAR TODOS LOS DUEÑOS Y MASCOTAS
        System.out.println("\n10. LIMPIANDO BASE DE DATOS...");
        mascotaDAO.eliminarTodos();
        duenoDAO.eliminarTodos();
        System.out.println("DATOS ELIMINADOS");

        HibernateUtil.shutdown();
    }

    public static void insertar5Mascotas(MascotaDAO mascotaDao) {
        Mascota[] mascotas = {
                new Mascota("Pepe", "Gato", 16.0, LocalDate.of(2100, 1, 21)),
                new Mascota("Luna", "Gato", 4.2, LocalDate.of(2023, 5, 10)),
                new Mascota("Toby", "Perro", 12.8, LocalDate.of(2022, 3, 15)),
                new Mascota("Kiwi", "Conejo", 1.3, LocalDate.of(2024, 12, 1)),
                new Mascota("Simba", "Gato", 5.0, LocalDate.of(2023, 8, 20))
        };

        for (int i = 0; i < mascotas.length; i++) {
            mascotaDao.insertar(mascotas[i]);
            System.out.println("Mascota" + (i + 1) + " insertada " + mascotas[i].getNombre());
        }
    }

    public static void insertarTresDuenos(DuenoDAO duenoDAO) {
        Dueno[] duenos = {
                new Dueno("Ana López", "600111222", "Vigo"),
                new Dueno("Carlos Ruiz", "611222333", "Madrid"),
                new Dueno("Lucía Fernández", "622333444", "Barcelona")
        };

        for (int i = 0; i < duenos.length; i++) {
            duenoDAO.insertarConQuery(duenos[i]);
            System.out.println("Dueños" + (i + 1) + " insertado " + duenos[i].getNombre());
        }
    }

    public static void listarMascotas(MascotaDAO mascotaDAO) {
        List<Mascota> mascotas = mascotaDAO.listarTodos();
        for (Mascota mascota : mascotas) {
            System.out.println(mascota);
        }
    }

    public static void listarDuenos(DuenoDAO duenoDAO) {
        List<Dueno> duenos = duenoDAO.listarTodos();
        for (Dueno dueno : duenos) {
            System.out.println(dueno);
        }
    }
}