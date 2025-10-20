/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.gamemodelad;

import java.io.Serializable;
import java.util.Collection;
import javax.persistence.Basic;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.NamedQueries;
import javax.persistence.NamedQuery;
import javax.persistence.OneToMany;
import javax.persistence.Table;

/**
 *
 * @author dam218
 */
@Entity
@Table(name = "jugador")
@NamedQueries({
    @NamedQuery(name = "Jugador.findAll", query = "SELECT j FROM Jugador j"),
    @NamedQuery(name = "Jugador.findByPkjugador", query = "SELECT j FROM Jugador j WHERE j.pkjugador = :pkjugador"),
    @NamedQuery(name = "Jugador.findByAlias", query = "SELECT j FROM Jugador j WHERE j.alias = :alias")})
public class Jugador implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @Basic(optional = false)
    @Column(name = "pkjugador")
    private Integer pkjugador;
    @Basic(optional = false)
    @Column(name = "alias")
    private String alias;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "fkjugador")
    private Collection<Partida> partidaCollection;

    public Jugador() {
    }

    public Jugador(Integer pkjugador) {
        this.pkjugador = pkjugador;
    }

    public Jugador(Integer pkjugador, String alias) {
        this.pkjugador = pkjugador;
        this.alias = alias;
    }

    public Integer getPkjugador() {
        return pkjugador;
    }

    public void setPkjugador(Integer pkjugador) {
        this.pkjugador = pkjugador;
    }

    public String getAlias() {
        return alias;
    }

    public void setAlias(String alias) {
        this.alias = alias;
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
        hash += (pkjugador != null ? pkjugador.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Jugador)) {
            return false;
        }
        Jugador other = (Jugador) object;
        if ((this.pkjugador == null && other.pkjugador != null) || (this.pkjugador != null && !this.pkjugador.equals(other.pkjugador))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.mycompany.gamemodelad.Jugador[ pkjugador=" + pkjugador + " ]";
    }
    
}
