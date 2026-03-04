package com.proje.ytmProje.repository;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.proje.ytmProje.entity.KayipEsya;


@Repository
public interface KayipEsyaRepository extends JpaRepository<KayipEsya, Long>{
	List<KayipEsya> findByBildirimKullanici_Id(Long kullaniciId);
	List<KayipEsya> findByTeslimEdildiMiFalse();	
	
}