package com.proje.ytmProje.repository;


import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.proje.ytmProje.entity.MenuOgesi;


@Repository
public interface MenuRepository extends JpaRepository<MenuOgesi, Long> {
    List<MenuOgesi> findByKafeId(Long kafeId);
}