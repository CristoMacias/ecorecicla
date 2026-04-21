package com.api.api.entity;

import com.api.api.util.BigDecimalUtil;
import jakarta.persistence.*;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

/**
 * Entidad JPA que representa una entrega realizada por un usuario en un centro de reciclaje.
 * Cada entrega tiene un ID único, fecha y hora de realización, el ID del usuario que la realizó, el centro donde se hizo la entrega, el canal por el cual
 * se realizó y el total de puntos acumulados por esa entrega. Además, una entrega puede tener múltiples ítems asociados,
 * representados por la relación con la entidad EntregaItem.
 * La clase incluye métodos para agregar y eliminar ítems de la entrega, manteniendo la relación bidireccional entre
 * Entrega y EntregaItem. La anotación @Entity indica que esta clase es una entidad JPA, y @Table especifica el nombre de la tabla en la base de datos.
 * Cada campo está anotado con @Column para mapearlo a una columna de la tabla,
 * y se utilizan anotaciones de relación (@ManyToOne, @OneToMany) para definir las relaciones con otras entidades.
 */
@Entity
@Table(name = "entrega")
public class Entrega {
    // Tabla entregas: idEntrega, fechaHora, idUsuario, centro(FK), canal, puntosTotal.
    // Incluye List<EntregaItem> y método addItem() para mantener relación.
    @Id
    @Column(name = "id_entrega", nullable = false)
    private String idEntrega;
    @Column(nullable = false)
    private LocalDateTime fecha_hora;
    @Column(nullable = false)
    private String id_usuario;
    @ManyToOne(optional = false, fetch = FetchType.LAZY)
    @JoinColumn(name="id_centro", nullable = false)
    private Centro centro;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private CanalEntrega canal;
    @Column(nullable = false)
    private BigDecimal puntos_total;
    @OneToMany(mappedBy = "entrega", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<EntregaItem> items = new ArrayList<>();

    /**
     * Constructor por defecto requerido por JPA. No se deben inicializar campos aquí, ya que JPA se encarga de eso.
     */
    public Entrega(){}

    /**
     * Constructor con parámetros para crear una nueva entrega. Se deben proporcionar todos los campos obligatorios, excepto la lista de ítems que se puede agregar posteriormente.
     * @param idEntrega
     * @param fecha_hora
     * @param id_usuario
     * @param centro
     * @param canal
     * @param puntos_total
     */
    public Entrega(String idEntrega,LocalDateTime fecha_hora, String id_usuario, Centro centro,CanalEntrega canal ,BigDecimal puntos_total){
        this.idEntrega = idEntrega;
        this.fecha_hora = fecha_hora;
        this.id_usuario = id_usuario;
        this.centro = centro;
        this.canal = canal;
        this.puntos_total = puntos_total;
    }

    //GETTERS Y SETTERS

    public String getIdEntrega() {
        return idEntrega;
    }

    public void setIdEntrega(String idEntrega) {
        this.idEntrega = idEntrega;
    }

    public LocalDateTime getFechaHora() {
        return fecha_hora;
    }

    public void setFechaHora(LocalDateTime fecha_hora) {
        this.fecha_hora = fecha_hora;
    }

    public String getIdUsuario() {
        return id_usuario;
    }

    public void setIdUsuario(String id_usuario) {
        this.id_usuario = id_usuario;
    }

    public Centro getCentro() {
        return centro;
    }

    public void setCentro(Centro centro) {
        this.centro = centro;
    }

    public CanalEntrega getCanal() {
        return canal;
    }

    public void setCanal(CanalEntrega canal) {
        this.canal = canal;
    }

    public BigDecimal getPuntosTotal() {
        return puntos_total;
    }

    public void setPuntosTotal(BigDecimal puntos_total) {
        this.puntos_total = puntos_total;
    }

    public List<EntregaItem> getItems() {
        return items;
    }

    public void setItems(List<EntregaItem> items) {
        this.items = items;
    }

    public void addItem(EntregaItem item){
        items.add(item);
        item.setEntrega(this);
    }

    public void removeItem(EntregaItem item){
        items.remove(item);
        item.setEntrega(null);
    }
}
