package com.proje.ytmProje.repository;



import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.proje.ytmProje.entity.Kafe;


@Repository
public interface KafeRepository extends JpaRepository<Kafe, Long> {

		
}