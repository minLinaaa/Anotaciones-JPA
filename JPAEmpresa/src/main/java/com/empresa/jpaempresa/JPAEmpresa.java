/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.empresa.jpaempresa;

import com.empresa.modelo.Empleado;
import com.empresa.modelo.EmpleadoDAO;
import com.empresa.modelo.Estatus;
import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

import java.time.LocalDate;
import java.util.List;

public class JPAEmpresa {

    public static void main(String[] args) {

        EmpleadoDAO dao = new EmpleadoDAO();

        // INSERTAR
        Empleado e1 = new Empleado();
        e1.setNombre("Ana");
        e1.setApellido("Reyna");
        e1.setEmail("ana@email.com");
        e1.setSalario(15000.0);
        e1.setEstatus(Estatus.ACTIVO);
        e1.setFechaContratacion(LocalDate.now());

        dao.insertar(e1);

        // LISTAR
        System.out.println("=== LISTA DE EMPLEADOS ===");
        List<Empleado> lista = dao.listar();
        lista.forEach(e -> System.out.println(e.getNombre() + " - $" + e.getSalario()));

        // AUMENTAR SALARIO
        dao.aumentarSalario(e1.getId(), 10.0);

        System.out.println("=== DESPUÉS DE AUMENTO ===");
        lista = dao.listar();
        lista.forEach(e -> System.out.println(e.getNombre() + " - $" + e.getSalario()));

        // ELIMINAR
        dao.eliminar(e1.getId());

        System.out.println("=== DESPUÉS DE ELIMINAR ===");
        lista = dao.listar();
        lista.forEach(e -> System.out.println(e.getNombre() + " - $" + e.getSalario()));
    }
}