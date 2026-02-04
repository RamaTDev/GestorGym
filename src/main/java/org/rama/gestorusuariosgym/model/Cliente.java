package org.rama.gestorusuariosgym.model;

import java.util.Objects;

//clase modelo
public class Cliente {

    private int id;
    private String nombre;
    private String dni;
    private String contacto;
    private String fecha;
    private double cuota;
    private int estado; // 0 inactivo, 1 activo

    public Cliente(int id, String nombre, String dni, String contacto, String fecha, double cuota, int estado) {
        this.id = id;
        this.nombre = nombre;
        this.dni = dni;
        this.contacto = contacto;
        this.fecha = fecha;
        this.cuota = cuota;
        this.estado = estado;
    }

    public Cliente(int id){
        this.id=id;
    }

    public Cliente(){}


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

    public String getFecha() {
        return fecha;
    }

    public double getCuota() {
        return cuota;
    }

    public int getEstado() {
        return estado;
    }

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
                ", fecha='" + fecha + '\'' +
                ", cuota=" + cuota +
                ", estado=" + estado +
                '}';
    }
}
