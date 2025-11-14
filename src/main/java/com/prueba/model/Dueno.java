package com.prueba.model;

//postgres=# select * from dueño;
// id | nombre | telefono | ciudad
//----+--------+----------+--------
//(0 rows)

import javax.persistence.*;

@Entity
@Table(name="Dueño")
public class Dueno {




    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id")
    private Integer id;


    @Column(name = "Nombre")
    private String nombre;



    @Column(name = "Telefono")
    private String telefono;

    @Column(name = "Ciudad")
    private String ciudad;

    public Dueno(String nombre, String  telefono, String ciudad) {
        this.nombre = nombre;
        this.telefono = telefono;
        this.ciudad = ciudad;
    }

    public Dueno (){}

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

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }
    @Override
    public String toString() {
        return "Dueno{" +
                "id=" + id +
                ", nombre='" + nombre + '\'' +
                ", telefono=" + telefono +
                ", ciudad='" + ciudad + '\'' +
                '}';
    }
}
