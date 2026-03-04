package com.proje.ytmProje.repository;


import org.springframework.stereotype.Repository;

import com.proje.ytmProje.entity.Urun;

import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

@Repository
public interface UrunRepository extends JpaRepository<Urun, Long> {
    
    
    List<Urun> findByAdContainingIgnoreCase(String ad);   
    List<Urun> findBySatici_Id(Long saticiId); 
}