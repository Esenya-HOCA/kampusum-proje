package com.proje.ytmProje.service;


import java.util.List;

import com.proje.ytmProje.dto.KafeRequestDTO;
import com.proje.ytmProje.dto.KafeResponseDTO;



public interface IKafeService {

	 KafeResponseDTO kafeOlustur(KafeRequestDTO dto);
     KafeResponseDTO kafeGetir(Long id);
     List<KafeResponseDTO> tumKafeleriGetir();
     KafeResponseDTO kafeGuncelle(Long id, KafeRequestDTO dto);
     void kafeSil(Long id);
}