package com.prueba.model;

// id | nombre | especie | peso_kg | fecha_nacimiento | id_dueño
//----+--------+---------+---------+------------------+----------
//(0 rows)


import javax.persistence.*;
import java.time.LocalDate;
import java.util.Locale;

@Entity
@Table(name="Mascota")
public class Mascota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name="Id")
    private Integer id;


    @Column(name="Nombre",nullable = false)
    private String nombre;


    @Column(name="Especie")
    private String especie;

    @Column(name="Peso_kg")
    private double peso;

    @Column(name="fecha_nacimiento")
    private LocalDate fechaNacimiento;


    public Mascota(String nombre, String especie, double peso, LocalDate fechaNacimiento) {
        this.nombre = nombre;
        this.especie = especie;
        this.peso = peso;
        this.fechaNacimiento = fechaNacimiento;
    }

    public Mascota(){};


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getEspecie() {
        return especie;
    }

    public void setEspecie(String especie) {
        this.especie = especie;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public LocalDate getFechaNacimiento() {
        return fechaNacimiento;
    }

    public void setFechaNacimiento(LocalDate fechaNacimiento) {
        this.fechaNacimiento = fechaNacimiento;
    }

    @Override
    public String toString() {
        return "Mascota{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", especie='" + especie + '\'' +
                ", peso=" + peso +
                ", fechaNacimiento=" + fechaNacimiento +
                '}';
    }

}
