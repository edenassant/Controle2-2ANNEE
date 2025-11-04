package sio.devoir2magazine.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "article", schema = "bddMagazine")
public class Article {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idArticle", nullable = false)
    private Integer id;

    @Column(name = "titreArticle", nullable = false, length = 100)
    private String titreArticle;

    @Column(name = "nbFeuillets", nullable = false)
    private Integer nbFeuillets;

    @Column(name = "numPig", nullable = false)
    private Integer numPig;

    @Column(name = "numMag", nullable = false)
    private Integer numMag;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTitreArticle() {
        return titreArticle;
    }

    public void setTitreArticle(String titreArticle) {
        this.titreArticle = titreArticle;
    }

    public Integer getNbFeuillets() {
        return nbFeuillets;
    }

    public void setNbFeuillets(Integer nbFeuillets) {
        this.nbFeuillets = nbFeuillets;
    }

    public Integer getNumPig() {
        return numPig;
    }

    public void setNumPig(Integer numPig) {
        this.numPig = numPig;
    }

    public Integer getNumMag() {
        return numMag;
    }

    public void setNumMag(Integer numMag) {
        this.numMag = numMag;
    }

}