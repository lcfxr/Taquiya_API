/**Tenemos que entender que estamos reutilizando la bbdd del proyecto anteriori pero estas clases son nuevas ya que es un proyecto nuevo.
 * Antes javaFX no existia, solo se guardaba el nombre y la ciudad del lugar como texto dentro de un concierto, ahora tenemos una clase nueva con todas las columnas de la tabla
 * y la lista de sus conciertos. 
 * En CONCIERTTO antes todo era tipo String ahora lugar es un objeto Lugar ya no hay grupos con el cocnat y tiene una lista de tipos de ntrada con el OneToMany.
 * Antes eran clases imples, el DAO escribia el SQL y las llenaba con el ResulSet y no tenian relaciones; ahora son entidades con @Entit, @Id.... Hi8bernate las une solo con las tablas
 * sin escribir SQL. Las relaciones ahora estan con el @JsonManagedReference / @JsonBackReference para el JSON
*/

package com.taquiya.entity;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonManagedReference;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;


@Entity
@Table(name = "lugar")
public class Lugar {

    @Id
    @Column(name = "id_lugar", length = 9)
    private String idLugar;
    // columnas que se llaman igual en Java y en MySQL, por eso no llevan @Column
    private String nombre;
    private String tipo;
    private String direccion;
    private String ciudad;
    private Integer aforo;
    private Integer telefono;
    private String correo;

    @OneToMany(mappedBy = "lugar")
    //@JsonManagedReference: lado padre, en el JSON si enseña sus conciertos; evita el bucle infinito
    @JsonManagedReference("lugar-concierto")
    private List<Concierto> conciertos;

    public Lugar() {
    }

    public String getIdLugar() {
        return idLugar;
    }

    public void setIdLugar(String idLugar) {
        this.idLugar = idLugar;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public String getCiudad() {
        return ciudad;
    }

    public void setCiudad(String ciudad) {
        this.ciudad = ciudad;
    }

    public Integer getAforo() {
        return aforo;
    }

    public void setAforo(Integer aforo) {
        this.aforo = aforo;
    }

    public Integer getTelefono() {
        return telefono;
    }

    public void setTelefono(Integer telefono) {
        this.telefono = telefono;
    }

    public String getCorreo() {
        return correo;
    }

    public void setCorreo(String correo) {
        this.correo = correo;
    }

    public List<Concierto> getConciertos() {
        return conciertos;
    }

    public void setConciertos(List<Concierto> conciertos) {
        this.conciertos = conciertos;
    }
}
