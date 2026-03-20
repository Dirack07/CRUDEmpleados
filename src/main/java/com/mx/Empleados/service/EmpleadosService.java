package com.mx.Empleados.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import com.mx.Empleados.dao.IEmpleadosDao;
import com.mx.Empleados.dominio.Empleados;

@Service
public class EmpleadosService implements IEmpleadosService {

	
	@Autowired
	private IEmpleadosDao dao;
	
	@Override
	public Empleados guardar(Empleados e) {
		return dao.save(e);
	}

	@Override
	public Empleados editar(Empleados e) {
		return dao.save(e);
	}

	@Override
	public Empleados buscar(int id) {
		return dao.findById(id).orElse(null);
	}

	@Override
	public void eliminar(int id) {
		dao.deleteById(id);
	}

	@Override
	public List<Empleados> listar() {
		return dao.findAll(Sort.by(Sort.Direction.ASC, "id"));
	}
	
	public Empleados buscarPorNombre(String nombre) {
		return dao.findByNombreIgnoreCase(nombre);
	}
	
	public List<Empleados> buscarPorArea(int area){
		return dao.findByArea(area);
	}

}
