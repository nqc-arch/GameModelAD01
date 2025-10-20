/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gamemodelad;

import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Collection;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;

/**
 *
 * @author dam218
 */
@Entity
@Table(name = "juego")
@NamedQueries({
    @NamedQuery(name = "Juego.findAll", query = "SELECT j FROM Juego j"),
    @NamedQuery(name = "Juego.findByPkjuego", query = "SELECT j FROM Juego j WHERE j.pkjuego = :pkjuego"),
    @NamedQuery(name = "Juego.findByNombre", query = "SELECT j FROM Juego j WHERE j.nombre = :nombre"),
    @NamedQuery(name = "Juego.findByPvp", query = "SELECT j FROM Juego j WHERE j.pvp = :pvp")})
public class Juego implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "pkjuego")
    private Integer pkjuego;
    @Basic(optional = false)
    @Column(name = "nombre")
    private String nombre;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Column(name = "pvp")
    private BigDecimal pvp;
    @JoinColumn(name = "fkcategoria", referencedColumnName = "pkcategoria")
    @ManyToOne(optional = false)
    private Categoria fkcategoria;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "fkjuego")
    private Collection<Partida> partidaCollection;

    public Juego() {
    }

    public Juego(Integer pkjuego) {
        this.pkjuego = pkjuego;
    }

    public Juego(Integer pkjuego, String nombre) {
        this.pkjuego = pkjuego;
        this.nombre = nombre;
    }

    public Integer getPkjuego() {
        return pkjuego;
    }

    public void setPkjuego(Integer pkjuego) {
        this.pkjuego = pkjuego;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public BigDecimal getPvp() {
        return pvp;
    }

    public void setPvp(BigDecimal pvp) {
        this.pvp = pvp;
    }

    public Categoria getFkcategoria() {
        return fkcategoria;
    }

    public void setFkcategoria(Categoria fkcategoria) {
        this.fkcategoria = fkcategoria;
    }

    public Collection<Partida> getPartidaCollection() {
        return partidaCollection;
    }

    public void setPartidaCollection(Collection<Partida> partidaCollection) {
        this.partidaCollection = partidaCollection;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (pkjuego != null ? pkjuego.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Juego)) {
            return false;
        }
        Juego other = (Juego) object;
        if ((this.pkjuego == null && other.pkjuego != null) || (this.pkjuego != null && !this.pkjuego.equals(other.pkjuego))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.mycompany.gamemodelad.Juego[ pkjuego=" + pkjuego + " ]";
    }
    
}
