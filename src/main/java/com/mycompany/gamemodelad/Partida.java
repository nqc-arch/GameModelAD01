/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gamemodelad;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 *
 * @author dam218
 */
@Entity
@Table(name = "partida")
@NamedQueries({
    @NamedQuery(name = "Partida.findAll", query = "SELECT p FROM Partida p"),
    @NamedQuery(name = "Partida.findByPkpartida", query = "SELECT p FROM Partida p WHERE p.pkpartida = :pkpartida"),
    @NamedQuery(name = "Partida.findByFecha", query = "SELECT p FROM Partida p WHERE p.fecha = :fecha"),
    @NamedQuery(name = "Partida.findByPuntos", query = "SELECT p FROM Partida p WHERE p.puntos = :puntos")})
public class Partida implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "pkpartida")
    private Integer pkpartida;
    @Column(name = "fecha")
    @Temporal(TemporalType.DATE)
    private Date fecha;
    @Column(name = "puntos")
    private Integer puntos;
    @JoinColumn(name = "fkjuego", referencedColumnName = "pkjuego")
    @ManyToOne(optional = false)
    private Juego fkjuego;
    @JoinColumn(name = "fkjugador", referencedColumnName = "pkjugador")
    @ManyToOne(optional = false)
    private Jugador fkjugador;

    public Partida() {
    }

    public Partida(Integer pkpartida) {
        this.pkpartida = pkpartida;
    }

    public Integer getPkpartida() {
        return pkpartida;
    }

    public void setPkpartida(Integer pkpartida) {
        this.pkpartida = pkpartida;
    }

    public Date getFecha() {
        return fecha;
    }

    public void setFecha(Date fecha) {
        this.fecha = fecha;
    }

    public Integer getPuntos() {
        return puntos;
    }

    public void setPuntos(Integer puntos) {
        this.puntos = puntos;
    }

    public Juego getFkjuego() {
        return fkjuego;
    }

    public void setFkjuego(Juego fkjuego) {
        this.fkjuego = fkjuego;
    }

    public Jugador getFkjugador() {
        return fkjugador;
    }

    public void setFkjugador(Jugador fkjugador) {
        this.fkjugador = fkjugador;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (pkpartida != null ? pkpartida.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Partida)) {
            return false;
        }
        Partida other = (Partida) object;
        if ((this.pkpartida == null && other.pkpartida != null) || (this.pkpartida != null && !this.pkpartida.equals(other.pkpartida))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.mycompany.gamemodelad.Partida[ pkpartida=" + pkpartida + " ]";
    }
    
}
