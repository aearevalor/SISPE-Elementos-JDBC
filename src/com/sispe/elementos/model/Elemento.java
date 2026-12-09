package com.sispe.elementos.model;

import java.sql.Timestamp;

/**
 * Entidad de dominio que representa un elemento del inventario de SISPE.
 *
 * @author Anderson Estivens Arévalo Rodríguez
 * @version 1.0.0
 */
public class Elemento {

    private int idElemento;
    private String codigoInventario;
    private String nombreElemento;
    private String categoria;
    private String sedeCrea;
    private String estado;
    private Timestamp fechaRegistro;

    public Elemento() {
    }

    public Elemento(String codigoInventario, String nombreElemento, String categoria, String sedeCrea, String estado) {
        this.codigoInventario = codigoInventario;
        this.nombreElemento = nombreElemento;
        this.categoria = categoria;
        this.sedeCrea = sedeCrea;
        this.estado = estado;
    }

    public Elemento(int idElemento, String codigoInventario, String nombreElemento, String categoria, String sedeCrea, String estado, Timestamp fechaRegistro) {
        this.idElemento = idElemento;
        this.codigoInventario = codigoInventario;
        this.nombreElemento = nombreElemento;
        this.categoria = categoria;
        this.sedeCrea = sedeCrea;
        this.estado = estado;
        this.fechaRegistro = fechaRegistro;
    }

    public int getIdElemento() {
        return idElemento;
    }

    public void setIdElemento(int idElemento) {
        this.idElemento = idElemento;
    }

    public String getCodigoInventario() {
        return codigoInventario;
    }

    public void setCodigoInventario(String codigoInventario) {
        this.codigoInventario = codigoInventario;
    }

    public String getNombreElemento() {
        return nombreElemento;
    }

    public void setNombreElemento(String nombreElemento) {
        this.nombreElemento = nombreElemento;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getSedeCrea() {
        return sedeCrea;
    }

    public void setSedeCrea(String sedeCrea) {
        this.sedeCrea = sedeCrea;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public Timestamp getFechaRegistro() {
        return fechaRegistro;
    }

    public void setFechaRegistro(Timestamp fechaRegistro) {
        this.fechaRegistro = fechaRegistro;
    }

    @Override
    public String toString() {
        return String.format("| %-4d | %-14s | %-32s | %-14s | %-22s | %-13s | %-19s |",
                idElemento, codigoInventario, nombreElemento, categoria, sedeCrea, estado,
                fechaRegistro != null ? fechaRegistro.toString().substring(0, 19) : "N/A");
    }
}

