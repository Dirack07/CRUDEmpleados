package com.mx.Empleados.dominio;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Entity
@Table(name = "EMPLEADOS_DB")
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
@ToString
public class Empleados {
	
	@Id
	private int id;
	private String nombre;
	private int edad;
	private String departamento;
	private int area;
}
