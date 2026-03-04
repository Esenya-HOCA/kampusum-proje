package com.proje.ytmProje.service;



import java.util.List;

import com.proje.ytmProje.dto.KullaniciGuncelleRequestDTO;
import com.proje.ytmProje.dto.KullaniciRequestDTO;
import com.proje.ytmProje.dto.KullaniciResponseDTO;


public interface IKullaniciService {
    KullaniciResponseDTO kullaniciKaydet(KullaniciRequestDTO dto);
    KullaniciResponseDTO getById(Long id);
    List<KullaniciResponseDTO> tumunuGetir();
    KullaniciResponseDTO profilGuncelle(Long id, KullaniciGuncelleRequestDTO dto);
    void kullaniciSil(Long id);
}