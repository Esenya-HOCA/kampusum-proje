package com.proje.ytmProje.pattern.impl;


import org.springframework.stereotype.Component;

import com.proje.ytmProje.entity.Mesaj;
import com.proje.ytmProje.pattern.IMesajMediator;

import lombok.RequiredArgsConstructor;

@Component
@RequiredArgsConstructor
public class MesajMerkezi implements IMesajMediator {
    private final BildirimMerkezi bildirimMerkezi; 

    @Override
    public void ilet(Mesaj mesaj, String aliciKullaniciAdi) {
        bildirimMerkezi.yayinla(aliciKullaniciAdi, "Yeni bir mesajınız var: " + mesaj.getIcerik()); 
    }
}
