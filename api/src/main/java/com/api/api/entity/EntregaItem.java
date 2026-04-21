package com.api.api.entity;

import jakarta.persistence.*;

import java.math.BigDecimal;

/**
 * Entidad que representa un ítem de entrega, que asocia un residuo específico con una cantidad entregada y los puntos correspondientes.
 */
@Entity
@Table(name = "entrega_item")
public class EntregaItem {


    // Tabla entrega_items: id_autoincrement, entrega(FK), residuo(FK), cantidad, puntosItem.
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idItem;
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name="id_entrega", nullable = false)
    private Entrega entrega;
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name="id_residuo", nullable = false)
    private Residuo residuo;
    @Column(nullable = false)
    private BigDecimal cantidad;
    @Column(nullable = false)
    private BigDecimal puntos_item;

    /**
     * Constructor protegido para uso de JPA.
     */
    protected EntregaItem(){}

    /**
     * Constructor para crear un nuevo EntregaItem con los datos necesarios.
     * @param residuo el residuo asociado al ítem de entrega
     * @param cantidad la cantidad entregada del residuo
     * @param puntos_item los puntos correspondientes a la cantidad entregada
     */
    public EntregaItem(Residuo residuo, BigDecimal cantidad, BigDecimal puntos_item){
        this.residuo = residuo;
        this.cantidad = cantidad;
        this.puntos_item = puntos_item;
    }


    // GETTERS Y SETTERS
    public Long getIdItem() {
        return idItem;
    }

    public Entrega getEntrega() {
        return entrega;
    }

    public void setEntrega(Entrega entrega) {
        this.entrega = entrega;
    }

    public Residuo getResiduo() {
        return residuo;
    }

    public void setResiduo(Residuo residuo) {
        this.residuo = residuo;
    }

    public BigDecimal getCantidad() {
        return cantidad;
    }

    public void setCantidad(BigDecimal cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPuntosItem() {
        return puntos_item;
    }

    public void setPuntosItem(BigDecimal puntos_item) {
        this.puntos_item = puntos_item;
    }

}
