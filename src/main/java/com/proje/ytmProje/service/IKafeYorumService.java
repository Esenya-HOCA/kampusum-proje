package com.proje.ytmProje.service;


import java.util.List;

import com.proje.ytmProje.dto.KafeYorumRequestDTO;
import com.proje.ytmProje.dto.KafeYorumResponseDTO;

public interface IKafeYorumService {
    KafeYorumResponseDTO yeniYorumEkle(KafeYorumRequestDTO dto);
    List<KafeYorumResponseDTO> getKullaniciyaGore(Long kullaniciId);
    List<KafeYorumResponseDTO> getKafeyeGore(Long kafeId);
    KafeYorumResponseDTO yorumGuncelle(Long id, KafeYorumRequestDTO dto);
    void yorumSil(Long id);
}
