package com.mx.Empleados.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.mx.Empleados.dominio.Empleados;
import com.mx.Empleados.service.EmpleadosService;

@RestController
@RequestMapping("Empleados")
public class EmpleadosWS {
	
	@Autowired
	private EmpleadosService service;
	
	@GetMapping("listar")
	public List<Empleados> listar(){
		return service.listar();
	}

	@PostMapping("guardar")
	public Empleados guardar(@RequestBody Empleados e) {
		return service.guardar(e);
	}
	
	@GetMapping("buscar/{id}")
	public Empleados buscar(@PathVariable int id) {
		return service.buscar(id);
	}

	@PutMapping("editar")
	public Empleados editar(@RequestBody Empleados e) {
		return service.editar(e);
	}

	@DeleteMapping("eliminar/{id}")
	public void eliminar(@PathVariable int id) {
		service.eliminar(id);
	}
	
	@GetMapping("buscarPorNombre/{nombre}")
	public Empleados buscarPorNombre(@PathVariable String nombre) {
		return service.buscarPorNombre(nombre);
	}
	
	@GetMapping("buscarPorArea/{area}")
	public List<Empleados> buscarPorTipo(@PathVariable int area){
		return service.buscarPorArea(area);
	}
}
 

