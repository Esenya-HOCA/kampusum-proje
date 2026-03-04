package com.proje.ytmProje.service;


import java.util.List;

import com.proje.ytmProje.dto.BildirimRequestDTO;
import com.proje.ytmProje.dto.BildirimResponseDTO;


public interface IBildirimService {
	
    BildirimResponseDTO bildirimOlustur(BildirimRequestDTO istek);
    List<BildirimResponseDTO> kullaniciBildirimleri(Long kullaniciId);
    List<BildirimResponseDTO> okunmamisBildirimleriGetir(Long kullaniciId);
    void bildirimOkunduIsaretle(Long bildirimId);
    
    void bildirimSil(Long bildirimId);
    void tumBildirimleriSil(Long kullaniciId);
    
}