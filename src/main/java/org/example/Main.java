package org.example;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;

import java.math.BigDecimal;
import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) throws Exception {
        EntityManagerFactory emf = Persistence.createEntityManagerFactory("guille");
        EntityManager em = emf.createEntityManager();
        EntityTransaction tx = em.getTransaction();

        tx.begin();
        Producto p1 = new Producto("ordenador", new BigDecimal("15.7"));
        em.persist(p1);
        tx.commit();


        //consulta
        List<Producto> productos = em.createQuery("SELECT p FROM Producto p", Producto.class).getResultList();
        for (Producto producto : productos) {
            System.out.println("el Id es " + producto.getId() + ", el nombre es " + producto.getNombre() + " y el precio es " + producto.getPrecio());
        }
        em.close();
        emf.close();
    }
}