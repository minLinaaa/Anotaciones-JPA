/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.empresa.modelo;

import com.empresa.util.JPAUtil;
import javax.persistence.EntityManager;
import java.util.List;

/**
 *
 * @author anapa
 */
public class EmpleadoDAO {
    // INSERTAR
    public void insertar(Empleado e) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.persist(e);
        em.getTransaction().commit();
        em.close();
    }

    // ACTUALIZAR
    public void actualizar(Empleado e) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        em.merge(e);
        em.getTransaction().commit();
        em.close();
    }

    // ELIMINAR
    public void eliminar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        em.getTransaction().begin();
        Empleado e = em.find(Empleado.class, id);
        if (e != null) {
            em.remove(e);
        }
        em.getTransaction().commit();
        em.close();
    }

    // BUSCAR POR ID
    public Empleado buscar(Long id) {
        EntityManager em = JPAUtil.getEntityManager();
        Empleado e = em.find(Empleado.class, id);
        em.close();
        return e;
    }

    // LISTAR TODOS
    public List<Empleado> listar() {
        EntityManager em = JPAUtil.getEntityManager();
        List<Empleado> lista = em.createQuery("SELECT e FROM Empleado e", Empleado.class)
                                 .getResultList();
        em.close();
        return lista;
    }

    // AUMENTAR SALARIO (CON TRANSACCIÓN)
    public void aumentarSalario(Long id, Double porcentaje) {
        EntityManager em = JPAUtil.getEntityManager();
        try {
            em.getTransaction().begin();

            Empleado e = em.find(Empleado.class, id);

            if (e != null) {
                Double nuevoSalario = e.getSalario() + 
                        (e.getSalario() * porcentaje / 100);
                e.setSalario(nuevoSalario);
            }

            em.getTransaction().commit();

        } catch (Exception ex) {
            em.getTransaction().rollback();
            ex.printStackTrace();
        } finally {
            em.close();
        }
    }
}
