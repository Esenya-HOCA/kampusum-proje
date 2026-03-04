package com.proje.ytmProje.pattern;

 
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;

import com.proje.ytmProje.dto.KullaniciResponseDTO;
import com.proje.ytmProje.dto.ProfilOzetiResponseDTO;
import com.proje.ytmProje.service.IKafeYorumService;
import com.proje.ytmProje.service.IKayipEsyaService;
import com.proje.ytmProje.service.IKullaniciService;

@Component
@RequiredArgsConstructor
public class ProfilFacade {

    private final IKullaniciService kullaniciService;
    private final IKayipEsyaService kayipEsyaService;
    private final IKafeYorumService kafeYorumService;

    public ProfilOzetiResponseDTO tamProfilGetir(Long id) {
        KullaniciResponseDTO kullanici = kullaniciService.getById(id);

        ProfilOzetiResponseDTO profil = new ProfilOzetiResponseDTO();
        profil.setAd(kullanici.getAd());
        profil.setKullaniciAdi(kullanici.getKullaniciAdi());
        profil.setEposta(kullanici.getEposta());
        profil.setProfilFotoUrl(kullanici.getProfilFotoUrl());
        profil.setEgitimBilgileri(kullanici.getEgitimBilgileri());
        
       
        profil.setSonKayipEsyalar(kayipEsyaService.getKullaniciyaGore(id));
        profil.setSonYorumlar(kafeYorumService.getKullaniciyaGore(id));

        return profil;
    }
}
