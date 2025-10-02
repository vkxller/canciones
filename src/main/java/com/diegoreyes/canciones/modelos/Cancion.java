package com.diegoreyes.modelos;

import jakarta.persistence.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import java.util.Date;

//Entity , indica que esta clase es una entidad JPA, se mapea en la bd.
@Entity
@Table(name = "canciones") //Nombre de la tabla en la base de datos
public class Cancion {
    //Id marca como llave primaria
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY) //Generacion de id auto incrementable
    private Long id;

    //Column mapea la columna " " en la tabla canciones
    @Column(name = "titulo", nullable = false)
    private Strizng titulo;

    @Column(name = "artista", nullable = false)
    private String artista;

    @Column(name = "album")
    private String album;

    @Column(name = "genero")
    private String genero;

    @Column(name = "idioma")
    private String idioma;

    @CreationTimestamp //FAnotacion que asigna la fecha y hora actual al crear el registro
    @Temporal(TemporalType.TIMESTAMP) //Define el tipo temporal(fecha y hora)
    @Column(name = "fecha_creacion", updatable = false) //Marca la columna como no actualizable
    private Date fechaCreacion;  //Guarda la fecha de creacion del registro

    @UpdateTimestamp //Anotacion que asigna la fecha y hora actual
    @Temporal(TemporalType.TIMESTAMP) //Define el tipo temporal(fecha y hora)
    @Column(name = "fecha_actualizacion") //Mapea la columna
    private Date fechaActualizacion; //Guarda la fecha de la ultima actualizacion del registro(actual al momento)

    //Constructor vacío
    public Cancion() {}

    //Getters y Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getTitulo() { return titulo; }
    public void setTitulo(String titulo) { this.titulo = titulo; }

    public String getArtista() { return artista; }
    public void setArtista(String artista) { this.artista = artista; }

    public String getAlbum() { return album; }
    public void setAlbum(String album) { this.album = album; }

    public String getGenero() { return genero; }
    public void setGenero(String genero) { this.genero = genero; }

    public String getIdioma() { return idioma; }
    public void setIdioma(String idioma) { this.idioma = idioma; }

    public Date getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(Date fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public Date getFechaActualizacion() { return fechaActualizacion; }
    public void setFechaActualizacion(Date fechaActualizacion) { this.fechaActualizacion = fechaActualizacion; }
}