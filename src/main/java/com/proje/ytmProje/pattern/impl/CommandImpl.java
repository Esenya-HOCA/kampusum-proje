package com.proje.ytmProje.pattern.impl;


import org.springframework.stereotype.Component;

import com.proje.ytmProje.dto.BildirimRequestDTO;
import com.proje.ytmProje.entity.BildirimTuru;
import com.proje.ytmProje.entity.Kullanici;
import com.proje.ytmProje.entity.Urun;
import com.proje.ytmProje.entity.UrunDurum;
import com.proje.ytmProje.pattern.ICommand;
import com.proje.ytmProje.repository.KullaniciRepository;
import com.proje.ytmProje.repository.UrunRepository;
import com.proje.ytmProje.service.IBildirimService;



@Component
public class CommandImpl implements ICommand {

    private final UrunRepository urunRepository;
    private final KullaniciRepository kullaniciRepository;
    private final IBildirimService bildirimServisi;

    public CommandImpl(UrunRepository urunRepository, KullaniciRepository kullaniciRepository, IBildirimService bildirimService) {
        this.urunRepository = urunRepository;
        this.kullaniciRepository = kullaniciRepository;
        this.bildirimServisi = bildirimService;
    }

    @Override
    public void calistir(Long urunId, Long aliciId) {
        
        Urun urun = urunRepository.findById(urunId)
                .orElseThrow(() -> new RuntimeException("Ürün bulunamadı."));

        Kullanici alici = kullaniciRepository.findById(aliciId)
                .orElseThrow(() -> new RuntimeException("Alıcı bulunamadı."));

        if (urun.getDurum() != UrunDurum.SATISTA) {
            throw new IllegalStateException("Ürün satışta değil veya rezerve edilmiş.");
        }

        urun.setDurum(UrunDurum.SATILDI);
        urunRepository.save(urun);

        BildirimRequestDTO saticiBildirimIstegi = BildirimRequestDTO.builder()
                .aliciId(urun.getSatici().getId())
                .tur(BildirimTuru.URUN_SATILDI)
                .icerik(urun.getAd() + " ürünü başarıyla satıldı.")
                .ilgiliVarlikId(urun.getId())
                .build();

        bildirimServisi.bildirimOlustur(saticiBildirimIstegi);

        BildirimRequestDTO aliciBildirimIstegi = BildirimRequestDTO.builder()
                .aliciId(alici.getId())
                .tur(BildirimTuru.URUN_SATIN_ALINDI)
                .icerik(urun.getAd() + " ürünü başarıyla satın aldınız.")
                .ilgiliVarlikId(urun.getId())
                .build();

        bildirimServisi.bildirimOlustur(aliciBildirimIstegi);
    }
}
