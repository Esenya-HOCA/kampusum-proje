package com.proje.ytmProje.pattern.impl;

import org.springframework.stereotype.Component;

import com.proje.ytmProje.entity.Bildirim;
import com.proje.ytmProje.pattern.IObserver;

@Component
public class EmailObserver implements IObserver {
    @Override
    public void guncelle(Bildirim bildirim) {
    	if (bildirim == null || bildirim.getAlici() == null) {
            System.out.println("EMAIL HATASI: Bildirim alıcısı bulunamadı, mail gönderilemiyor.");
            return;
        }
        System.out.println("EMAIL GÖNDERİLDİ: " + bildirim.getAlici().getId() + 
                           " nolu kullanıcıya -> " + bildirim.getIcerik());
    }
}
