package org.rama.gestorusuariosgym.model;

import java.time.LocalDate;
import java.util.Objects;

//clase modelo
public class Cliente {

    private int id;
    private String nombre;
    private String dni;
    private String contacto;
    private LocalDate fechaIngreso;
    private LocalDate fechaVencimiento;
    private String estado;
    private double cuota;


    public Cliente( String nombre, String dni, String contacto, String fecha, double cuota) {
        this.nombre = nombre;
        this.dni = dni;
        this.contacto = contacto;
        this.fechaIngreso = LocalDate.parse(fecha);
        this.cuota = cuota;
    }

    public Cliente(int id, String nombre, String dni, String contacto, String fecha, double cuota) {
        this(nombre,dni,contacto,fecha,cuota);
        this.id = id;
    }


    public Cliente(int id){
        this.id=id;
    }

    public Cliente(){}

    //getters;

    public int getId() {
        return id;
    }

    public String getNombre() {
        return nombre;
    }

    public String getDni() {
        return dni;
    }

    public String getContacto() {
        return contacto;
    }

    public LocalDate getFechaIngreso() {
        return fechaIngreso;
    }

    public LocalDate getFechaVencimiento(){
        return this.fechaVencimiento;
    }

    public double getCuota() {
        return cuota;
    }

    public String getEstado() {
        return fechaVencimiento.isBefore(fechaIngreso) ? "Inactivo" : "Activo";
    }

    //fin getters

    //setters
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setDni(String dni) {
        this.dni = dni;
    }

    public void setContacto(String contacto) {
        this.contacto = contacto;
    }

    public void setCuota(double cuota) {
        this.cuota = cuota;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setFechaVencimiento(LocalDate fechaVencimiento) {
        this.fechaVencimiento = fechaVencimiento;
    }

    public void setFechaIngreso(LocalDate fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }
    //fin setters

    @Override
    public boolean equals(Object object) {
        if (object == null || getClass() != object.getClass()) return false;
        Cliente cliente = (Cliente) object;
        return id == cliente.id && Objects.equals(dni, cliente.dni);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, dni);
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", dni='" + dni + '\'' +
                ", contacto='" + contacto + '\'' +
                ", fechaIngreso='" + fechaIngreso + '\'' +
                ", FechaVencimiento = "+fechaVencimiento+'\''+
                ", cuota=" + cuota +
                '}';
    }
}
