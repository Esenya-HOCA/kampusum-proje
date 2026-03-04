package com.proje.ytmProje.service;


import java.util.List;

import com.proje.ytmProje.dto.UrunRequestDTO;
import com.proje.ytmProje.dto.UrunResponseDTO;

public interface IUrunYonetme {
    UrunResponseDTO urunEkle(UrunRequestDTO dto, Long saticiId);
    UrunResponseDTO urunGuncelle(Long urunId, UrunRequestDTO dto, Long saticiId);
    List<UrunResponseDTO> urunAra(String aramaKriteri);
    UrunResponseDTO urunGetir(Long urunId); 
    void ilanSil(Long urunId, Long saticiId); 
    void satinAl(Long urunId, Long aliciId);
}
