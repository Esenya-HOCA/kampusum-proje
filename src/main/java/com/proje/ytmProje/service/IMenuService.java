package com.proje.ytmProje.service;

import java.util.List;

import com.proje.ytmProje.dto.MenuRequestDTO;
import com.proje.ytmProje.dto.MenuResponseDTO;



public interface IMenuService {
    MenuResponseDTO menuEkle(MenuRequestDTO dto);
    List<MenuResponseDTO> menuyuGetir(Long kafeId);
    List<MenuResponseDTO> tumUrunleriListele(); 
    MenuResponseDTO urunGuncelle(Long id, MenuRequestDTO dto); 
    void urunSil(Long id); 
}
