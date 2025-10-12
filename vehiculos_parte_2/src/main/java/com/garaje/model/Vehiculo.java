/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.garaje.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

/**
 * Representa un vehículo dentro del sistema del garaje.
 * Contiene información general como placa, marca, modelo, color, propietario y año de fabricación.
 * 
 * <p>Esta clase está mapeada como una entidad JPA para permitir su persistencia en la base de datos.</p>
 * 
 * @author 
 * Edwin Gelvez y Joan Bernal
 * @version 1.0
 * @since 05/09/2025
 */
@Entity
public class Vehiculo {

    /** Identificador único del vehículo (clave primaria en la base de datos). */
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;
    
    /** Placa del vehículo. */
    private String placa;
    
    /** Marca del vehículo (por ejemplo, Toyota, Chevrolet, Renault). */
    private String marca;
    
    /** Modelo del vehículo (referencia específica de la marca). */
    private String modelo;
    
    /** Color del vehículo. */
    private String color;
    
    /** Nombre del propietario del vehículo. */
    private String propietario;
    
    /** Año de fabricación del vehículo. */
    private int anio;

    /**
     * Constructor vacío requerido por JPA y JavaBeans.
     */
    public Vehiculo() {
    }

    /**
     * Constructor completo que permite inicializar todos los atributos del vehículo.
     * 
     * @param id identificador único del vehículo
     * @param placa placa del vehículo
     * @param marca marca del vehículo
     * @param modelo modelo del vehículo
     * @param color color del vehículo
     * @param propietario nombre del propietario del vehículo
     * @param anio año de fabricación del vehículo
     */
    public Vehiculo(int id, String placa, String marca, String modelo, String color, String propietario, int anio) {
        this.id = id;
        this.placa = placa;
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.propietario = propietario;
        this.anio = anio;
    }

    /**
     * Obtiene el identificador único del vehículo.
     * 
     * @return id del vehículo
     */
    public int getId() {
        return id;
    }

    /**
     * Establece el identificador único del vehículo.
     * 
     * @param id identificador único
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * Obtiene la placa del vehículo.
     * 
     * @return placa del vehículo
     */
    public String getPlaca() {
        return placa;
    }

    /**
     * Establece la placa del vehículo.
     * 
     * @param placa placa del vehículo
     */
    public void setPlaca(String placa) {
        this.placa = placa;
    }

    /**
     * Obtiene la marca del vehículo.
     * 
     * @return marca del vehículo
     */
    public String getMarca() {
        return marca;
    }

    /**
     * Establece la marca del vehículo.
     * 
     * @param marca marca del vehículo
     */
    public void setMarca(String marca) {
        this.marca = marca;
    }

    /**
     * Obtiene el modelo del vehículo.
     * 
     * @return modelo del vehículo
     */
    public String getModelo() {
        return modelo;
    }

    /**
     * Establece el modelo del vehículo.
     * 
     * @param modelo modelo del vehículo
     */
    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    /**
     * Obtiene el color del vehículo.
     * 
     * @return color del vehículo
     */
    public String getColor() {
        return color;
    }

    /**
     * Establece el color del vehículo.
     * 
     * @param color color del vehículo
     */
    public void setColor(String color) {
        this.color = color;
    }

    /**
     * Obtiene el nombre del propietario del vehículo.
     * 
     * @return propietario del vehículo
     */
    public String getPropietario() {
        return propietario;
    }

    /**
     * Establece el nombre del propietario del vehículo.
     * 
     * @param propietario nombre del propietario del vehículo
     */
    public void setPropietario(String propietario) {
        this.propietario = propietario;
    }

    /**
     * Obtiene el año de fabricación del vehículo.
     * 
     * @return año de fabricación
     */
    public int getAnio() {
        return anio;
    }

    /**
     * Establece el año de fabricación del vehículo.
     * 
     * @param anio año de fabricación del vehículo
     */
    public void setAnio(int anio) {
        this.anio = anio;
    }
}
