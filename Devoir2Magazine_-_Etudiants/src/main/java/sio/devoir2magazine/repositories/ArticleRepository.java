package sio.devoir2magazine.repositories;


//import sio.tp2.dto.TicketUser;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import sio.devoir2magazine.entities.Article;
import sio.devoir2magazine.entities.Magazine;
import sio.devoir2magazine.entities.Pigiste;
import sio.devoir2magazine.entities.Posseder;
import sio.devoir2magazine.entities.PossederId;
import sio.devoir2magazine.entities.Specialite;
import sio.devoir2magazine.repositories.ArticleRepository;
//import sio.devoir2magazine.repositories.MagazineRepository;
//import sio.devoir2magazine.repositories.PigisteRepository;
//import sio.devoir2magazine.repositories.PossederRepository;
//import sio.devoir2magazine.repositories.PossederId;
//import sio.devoir2magazine.repositories.Specialite;


import java.time.LocalDate;
import java.util.List;
@Repository
public interface ArticleRepository extends JpaRepository <Article,Integer>
{
    @Override
    List<Article> findAll();




    List<Article> findArticlesByNumMag(int numMag);
    @Override
    <S extends Article> S save(S entity);

    }





