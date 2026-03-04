package com.proje.ytmProje.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.proje.ytmProje.entity.Mesaj;



@Repository
public interface MesajRepository extends JpaRepository<Mesaj, Long> {
    
    List<Mesaj> findByAliciAdiOrderByTarihDesc(String aliciAdi);
    List<Mesaj> findByGonderenAdiOrderByTarihDesc(String gonderenAdi);
}
