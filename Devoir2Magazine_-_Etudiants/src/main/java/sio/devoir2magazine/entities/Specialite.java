package sio.devoir2magazine.entities;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "specialite", schema = "bddMagazine")
public class Specialite {
    @Id
    @Column(name = "idSpe", nullable = false)
    private Integer id;

    @Column(name = "nomSpe", nullable = false, length = 100)
    private String nomSpe;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNomSpe() {
        return nomSpe;
    }

    public void setNomSpe(String nomSpe) {
        this.nomSpe = nomSpe;
    }

}