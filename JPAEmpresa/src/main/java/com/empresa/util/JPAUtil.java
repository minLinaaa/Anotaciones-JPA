/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.empresa.util;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;


/**
 *
 * @author anapa
 */
public class JPAUtil {
     private static final EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("EmpresaPU");

    public static EntityManager getEntityManager() {
        return emf.createEntityManager();
    }
}
