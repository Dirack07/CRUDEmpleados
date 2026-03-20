package com.mx.Empleados.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.mx.Empleados.dominio.Empleados;

@Repository
public interface IEmpleadosDao extends JpaRepository<Empleados, Integer>{
	
	/*
	 * Estos metodos pertenecen a Spring Data JPA. SOn Query Methods que generan una consulta automatica directamente
	 * en la base de datos a partir del nombre del metodo
	 */
	
	Empleados findByNombreIgnoreCase(String nombre);
	
	List<Empleados> findByArea(int area);

}