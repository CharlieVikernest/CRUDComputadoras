package com.mx.Computadoras.controller;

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

import com.mx.Computadoras.dominio.Computadora;
import com.mx.Computadoras.service.IComputadoraService;

@RestController //Convierte la clase en un controlador de tipo REST
@RequestMapping(path = "/api/Compu") // Define la ruta de acceso a la clase controladora
public class ComputadorasController {

	@Autowired
		private IComputadoraService service;
	/* URL = protocolo://host:puerto/Path
	 *
	 * Path = requestMapping/endpoint
	 * 
	 * URL: http://localhost:8001/api/Compu/listar
	 * 
	 */

	@GetMapping(value = "listar")
	public List<Computadora> listar(){
	    return service.listar();
	}

	/* http://localhost:8001/api/Compu/guardar
	 *
	 * Serializacion: Java -> JSON
	 * Descerializacion: JSON -> Java
	 * 
	 * @RequestBody deserializa el cuerpo de a peticion (JSON) en un objeto 
	 * de tipo Java.
	 * 
	 * La serializacion Spring la hace de forma automatica
	 */
	@PostMapping(value = "guardar")
    public Computadora guardar(@RequestBody Computadora compu) {
        return service.guardar(compu);
    }

    @PutMapping(value = "editar")
    public Computadora editar(@RequestBody Computadora compu) {
        return service.editar(compu);
    }

    //http://localhost:8001/api/Compu/buscar/1
    @GetMapping(value = "buscar/{id}")
    public Computadora buscar(@PathVariable int id) {
        return service.buscar(id);
    }

    @DeleteMapping(value = "eliminar/{id}")
    public void eliminar(@PathVariable int id) {
        service.eliminar(id);
    }

}
	

