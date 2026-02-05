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
    private LocalDate vencimiento;
    private double cuota;


    public Cliente( String nombre, String dni, String contacto,double cuota) {
        this.nombre = nombre;
        this.dni = dni;
        this.contacto = contacto;
        this.cuota = cuota;
    }

    public Cliente(int id, String nombre, String dni, String contacto, String fecha, String vencimiento,double cuota) {
        this(nombre,dni,contacto,cuota);
        this.fechaIngreso = LocalDate.parse(fecha);
        this.vencimiento = LocalDate.parse(vencimiento);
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

    public LocalDate getVencimiento(){
        return this.vencimiento;
    }

    public double getCuota() {
        return cuota;
    }

    public String getEstado() {
        if(vencimiento == null)
            return "Sin Fecha";
        else
            return vencimiento.isBefore(fechaIngreso) ? "Inactivo" : "Activo";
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

    public void setVencimiento(LocalDate vencimiento) {
        this.vencimiento = vencimiento;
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
                ", FechaVencimiento = "+ vencimiento +'\''+
                ", cuota=" + cuota +
                '}';
    }
}
