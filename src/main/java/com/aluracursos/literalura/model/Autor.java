package com.aluracursos.literalura.model;

import jakarta.persistence.*;

@Entity
@Table(name = "autores")
public class Autor {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private Integer anoNacimiento;
    private Integer anoDefuncion;
    private String nombre;

    public Autor(DatosAutor a) {
        this.anoNacimiento = a.anoNacimiento();
        this.anoDefuncion = a.anoDefuncion();
        this.nombre = a.nombre();
    }

    protected Autor(){

    }

    public Integer getAnoNacimiento() {
        return anoNacimiento;
    }

    public void setAnoNacimiento(Integer anoNacimiento) {
        this.anoNacimiento = anoNacimiento;
    }

    public Integer getAnoDefuncion() {
        return anoDefuncion;
    }

    public void setAnoDefuncion(Integer anoDefuncion) {
        this.anoDefuncion = anoDefuncion;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "id=" + id +
                ", año de nacimiento=" + anoNacimiento +
                ", año de defuncion=" + anoDefuncion +
                ", nombre='" + nombre;
    }
}
