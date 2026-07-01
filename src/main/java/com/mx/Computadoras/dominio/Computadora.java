package com.mx.Computadoras.dominio;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity//Indica que la clase representa una tabla en la bd
@Table(name = "COMPUTADORAS_DB")//permite especificar el nombre de la tabla
public class Computadora {

    @Id//indica cual atributo es la pk d ela tabla
    @Column(name = "ID_COMPU")//Relaciona un atributo con la columna en la tabla
    private Integer id;
    @Column(name = "MARCA")
    private String marca;
    @Column(name = "MODELO")
    private String modelo;
    @Column(name = "RAM")
    private Integer ram;
    @Column(name = "PRECIO")
    private Double precio;

    public Computadora(Integer id, String marca, String modelo, Integer ram, Double precio) {
        this.id = id;
        this.marca = marca;
        this.modelo = modelo;
        this.ram = ram;
        this.precio = precio;
    }

	public Computadora() {
		
	}

	@Override
	public String toString() {
		return "Computadora [id=" + id + ", marca=" + marca + ", modelo=" + modelo + ", ram=" + ram + ", precio="
				+ precio + "]";
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public Integer getRam() {
		return ram;
	}

	public void setRam(Integer ram) {
		this.ram = ram;
	}

	public Double getPrecio() {
		return precio;
	}

	public void setPrecio(Double precio) {
		this.precio = precio;
	}
	
}

    
    