package com.proje.ytmProje.pattern.impl;


import org.springframework.stereotype.Component;

import com.proje.ytmProje.entity.Bildirim;
import com.proje.ytmProje.pattern.IObserver;


@Component
public class SMSObserver implements IObserver{

	@Override
	public void guncelle(Bildirim bildirim) {
		if (bildirim == null || bildirim.getAlici() == null) {
            System.out.println("SMS HATASI: Bildirim alıcısı bulunamadı, mail gönderilemiyor.");
            return;
        }
		System.out.println("SMS GÖNDERİLDİ: " + bildirim.getTur() + 
                " türündeki bildirim iletildi.");
		
	}

}