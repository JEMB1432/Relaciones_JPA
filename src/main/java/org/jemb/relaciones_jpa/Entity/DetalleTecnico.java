package org.jemb.relaciones_jpa.Entity;

import jakarta.persistence.*;

@Entity
@Table(name = "detalles_tecnicos")
public class DetalleTecnico {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String especificaciones;
    private String garantia;
    private String fabricante;

    @OneToOne(mappedBy = "detalle")
    private Producto producto;

    public DetalleTecnico() {
    }

    public DetalleTecnico(String especificaciones, String garantia, String fabricante) {
        this.especificaciones = especificaciones;
        this.garantia = garantia;
        this.fabricante = fabricante;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getEspecificaciones() {
        return especificaciones;
    }

    public void setEspecificaciones(String especificaciones) {
        this.especificaciones = especificaciones;
    }

    public String getGarantia() {
        return garantia;
    }

    public void setGarantia(String garantia) {
        this.garantia = garantia;
    }

    public String getFabricante() {
        return fabricante;
    }

    public void setFabricante(String fabricante) {
        this.fabricante = fabricante;
    }

    public Producto getProducto() {
        return producto;
    }

    public void setProducto(Producto producto) {
        this.producto = producto;
    }
}
