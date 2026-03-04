package com.proje.ytmProje.service;

import java.util.List;

import com.proje.ytmProje.dto.MesajRequestDTO;
import com.proje.ytmProje.dto.MesajResponseDTO;


public interface IMesajlasmaService {
    MesajResponseDTO mesajGonder(MesajRequestDTO dto);
    List<MesajResponseDTO> mesajlariGetir(String kullaniciAdi);
    MesajResponseDTO mesajGuncelle(Long id, String yeniIcerik);
    void mesajSil(Long id);
}
