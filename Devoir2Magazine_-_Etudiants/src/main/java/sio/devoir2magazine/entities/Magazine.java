package sio.devoir2magazine.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "magazine", schema = "bddMagazine")
public class Magazine {
    @Id
    @Column(name = "idMag", nullable = false)
    private Integer id;

    @Column(name = "nomMag", nullable = false, length = 100)
    private String nomMag;

    @Column(name = "numSpecialite", nullable = false)
    private Integer numSpecialite;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNomMag() {
        return nomMag;
    }

    public void setNomMag(String nomMag) {
        this.nomMag = nomMag;
    }

    public Integer getNumSpecialite() {
        return numSpecialite;
    }

    public void setNumSpecialite(Integer numSpecialite) {
        this.numSpecialite = numSpecialite;
    }

}