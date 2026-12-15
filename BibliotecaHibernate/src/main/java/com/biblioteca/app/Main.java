
package com.biblioteca.app;

import com.biblioteca.modelo.Autor;
import com.biblioteca.modelo.Libro;
import com.biblioteca.util.HibernateUtil;

import org.hibernate.Session;
import org.hibernate.Transaction;

public class Main {

    public static void main(String[] args) {

        try {
        	System.out.println("----Create----");
            // CREATE: insertar autor y libro
            Long idLibro;

            try (Session session = HibernateUtil
                    .getSessionFactory().openSession()) {

                Transaction tx = session.beginTransaction();

                Autor autor = new Autor(
                    "Jorge Luis Borges",
                    "Argentina"
                );

                session.persist(autor);

                Libro libro = new Libro(
                    "Ficciones",
                    "9788420633139",
                    autor
                );

                session.persist(libro);

                tx.commit();

                idLibro = libro.getIdLibro();

                System.out.println("Libro insertado correctamente.");
            }
            System.out.println("----READ----");
            // READ: consultar libro
            try (Session session = HibernateUtil
                    .getSessionFactory().openSession()) {

                Libro libro = session.get(Libro.class, idLibro);

                if (libro != null) {
                    System.out.println(
                        "Libro encontrado: " + libro.getTitulo()
                    );

                    System.out.println(
                        "Autor: " + libro.getAutor().getNombre()
                    );
                }
            }
            System.out.println("----Update----");
            // UPDATE: modificar título
            try (Session session = HibernateUtil
                    .getSessionFactory().openSession()) {

                Transaction tx = session.beginTransaction();

                Libro libro = session.get(Libro.class, idLibro);

                if (libro != null) {
                    libro.setTitulo("Ficciones - Edición actualizada");
                    System.out.println("Libro modificado.");
                }
                tx.commit();
            }
            System.out.println("----DELETE----");
            // DELETE: eliminar libro
            try (Session session = HibernateUtil
                    .getSessionFactory().openSession()) {

                Transaction tx = session.beginTransaction();

                Libro libro = session.get(Libro.class, idLibro);

                if (libro != null) {
                    session.remove(libro);
                    System.out.println("Libro eliminado.");
                }

                tx.commit();
            }

        } catch (Exception e) {
            e.printStackTrace();

        } finally {
            HibernateUtil.shutdown();
        }
    }
}
