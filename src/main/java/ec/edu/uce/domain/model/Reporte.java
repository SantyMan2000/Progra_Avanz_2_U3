package ec.edu.uce.domain.model;

import java.time.LocalDateTime;
 
import io.quarkus.hibernate.orm.panache.PanacheEntityBase;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
 
@Entity
@Table(name = "reporte")
public class Reporte extends PanacheEntityBase {
 
    @Id
    @SequenceGenerator(name = "seq_reporte_generador", sequenceName = "seq_reporte", allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "seq_reporte_generador")
 
    @Column(name = "rep_id")
    private Integer id;
    @Column(name = "rep_titulo")
    private String titulo;
    @Column(name = "rep_descripcion")
    private String descripcion;
    @Column(name = "rep_autor")
    private String autor;
    @Column(name = "rep_fecha")
    private LocalDateTime fecha;
    @Column(name = "rep_estado")
    private String estado;
   
    // AÑADE ESTO SI LA BASE DE DATOS TE SIGUE DANDO ERROR POR COLUMNAS FALTANTES
    @Column(name = "id", insertable = false, updatable = false)
    private Integer idAux;

    public Integer getId() {
        return id;
    }
    public void setId(Integer id) {
        this.id = id;
    }
    public String getTitulo() {
        return titulo;
    }
    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }
    public String getDescripcion() {
        return descripcion;
    }
    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }
    public String getAutor() {
        return autor;
    }
    public void setAutor(String autor) {
        this.autor = autor;
    }
    public LocalDateTime getFecha() {
        return fecha;
    }
    public void setFecha(LocalDateTime fecha) {
        this.fecha = fecha;
    }
    public String getEstado() {
        return estado;
    }
    public void setEstado(String estado) {
        this.estado = estado;
    }
 
   
 
}
 