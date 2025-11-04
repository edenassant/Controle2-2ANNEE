package sio.devoir2magazine.services;



//import sio.tp2.dto.TicketUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import sio.devoir2magazine.entities.Article;
import sio.devoir2magazine.entities.Magazine;
import sio.devoir2magazine.entities.Pigiste;
import sio.devoir2magazine.entities.Posseder;
import sio.devoir2magazine.entities.PossederId;
import sio.devoir2magazine.entities.Specialite;
import sio.devoir2magazine.repositories.ArticleRepository;
import sio.devoir2magazine.repositories.MagazineRepository;
import sio.devoir2magazine.repositories.PigisteRepository;
import sio.devoir2magazine.repositories.PossederRepository;
//import sio.devoir2magazine.repositories.PossederId;
//import sio.devoir2magazine.repositories.Specialite;
import sio.devoir2magazine.repositories.MagazineRepository;

import org.springframework.stereotype.Service;


import java.time.LocalDate;
import java.util.List;
@Service
public class ArticleService
{
    private ArticleRepository articleRepository;
    private MagazineRepository magazineRepository;


    public ArticleService(ArticleRepository articleRepository, MagazineRepository magazineRepository)
    {
        this.articleRepository = articleRepository;
        this.magazineRepository = magazineRepository;
    }

    public List<Article> findAll()
    {
        return articleRepository.findAll();
    }

    public List<Article> getArticlesByMagazine(int idMagazine) {
        return articleRepository.findArticlesByNumMag(idMagazine);
    }


    public void ajouterArticle(Magazine magazine, String titreArticle, int nbFeuillets, Pigiste pigiste) {
        Article article = new Article();
        article.setTitreArticle(titreArticle);
        article.setNbFeuillets(nbFeuillets);
        article.setNumMag(magazine.getId());
        article.setNumPig(pigiste.getId());
        articleRepository.save(article);
    }
}



