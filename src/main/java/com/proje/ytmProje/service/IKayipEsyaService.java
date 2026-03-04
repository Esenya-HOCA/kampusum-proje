package com.proje.ytmProje.service;

import java.util.List;

import com.proje.ytmProje.dto.KayipEsyaRequestDTO;
import com.proje.ytmProje.dto.KayipEsyaResponseDTO;

public interface IKayipEsyaService {
    KayipEsyaResponseDTO ilanVer(KayipEsyaRequestDTO dto, String stratejiTipi);
    List<KayipEsyaResponseDTO> tumunuListele();
    List<KayipEsyaResponseDTO> getKullaniciyaGore(Long kullaniciId);
    KayipEsyaResponseDTO ilanGuncelle(Long id, KayipEsyaRequestDTO dto); 
    void ilanSil(Long id);

}
