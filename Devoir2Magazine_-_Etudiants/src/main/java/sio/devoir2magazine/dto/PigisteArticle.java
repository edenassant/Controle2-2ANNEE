package sio.devoir2magazine.dto;

public class PigisteArticle {


        private  int numero;
        private String nom;
        private int nbPage;
        private String nomPig;

    public PigisteArticle(int numero, String nom, int nbPage, String nompig) {
        this.numero = numero;
        this.nom = nom;
        this.nbPage = nbPage;
        this.nomPig = nompig;
    }



    public int getNumero() {
        return numero;
    }

    public void setNumero(int numero) {
        this.numero = numero;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public int getNbPage() {
        return nbPage;
    }

    public void setNbPage(int nbPage) {
        this.nbPage = nbPage;
    }

}
