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


import org.springframework.stereotype.Service;


import java.time.LocalDate;
import java.util.Collections;
import java.util.List;
@Service
public class MagazineService
{
    private MagazineRepository magazineRepository;


    public MagazineService(MagazineRepository magazineRepository)
    {
        this.magazineRepository = magazineRepository;
    }

    public List<Magazine> findAll()
    {
        return magazineRepository.findAll();
    }
    public Magazine findById(int id) {
        return magazineRepository.findById(id).orElse(null);
    }

}
