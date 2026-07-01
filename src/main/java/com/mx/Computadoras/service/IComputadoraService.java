package com.mx.Computadoras.service;

import java.util.List;

import com.mx.Computadoras.dominio.Computadora;

public interface IComputadoraService {
	
	Computadora guardar(Computadora compu);
	
	Computadora editar(Computadora compu);
	
	Computadora buscar(int id);
	
	void eliminar(int id);
	
	List<Computadora> listar();

}
