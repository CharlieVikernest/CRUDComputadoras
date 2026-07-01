package com.mx.Computadoras.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.mx.Computadoras.dao.IComputadorasDao;
import com.mx.Computadoras.dominio.Computadora;

@Service
public class ComputadorasService implements IComputadoraService{
	
	//Inyeccion de dependencia
	@Autowired
	private IComputadorasDao dao;

	@Override
	public Computadora guardar(Computadora compu) {
	    return dao.save(compu);
	}

	@Override
	public Computadora editar(Computadora compu) {
	    return dao.save(compu);
	}
	
	@Override
	public Computadora buscar(int id) {
	    return dao.findById(id).orElse(null);
	}
	
	@Override
	public void eliminar(int id) {
	    dao.deleteById(id);
	}
	@Override
	public List<Computadora> listar() {
		return (List<Computadora>) dao.findAll();
		}
}
