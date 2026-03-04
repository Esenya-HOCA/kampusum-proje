package com.proje.ytmProje.pattern.impl;


import org.springframework.stereotype.Component;

import com.proje.ytmProje.entity.Bildirim;
import com.proje.ytmProje.pattern.BildirimKonusu;
import com.proje.ytmProje.pattern.IObserver;

import java.util.ArrayList;
import java.util.List;

@Component
public class BildirimMerkezi implements BildirimKonusu {

    private final List<IObserver> gozlemciler = new ArrayList<>();

	@Override
	public void gozlemciEkle(IObserver gozlemci) {
		gozlemciler.add(gozlemci);
	}

	@Override
	public void gozlemciCikar(IObserver gozlemci) {
		gozlemciler.remove(gozlemci);
		
	}

	@Override
	public void gozlemcilereBildir(Bildirim bildirim) {
		for (IObserver gozlemci : gozlemciler) {
          gozlemci.guncelle(bildirim);
      }
		
	}
	
	public void yayinla(String alici, String icerik) {
        Bildirim bildirim = new Bildirim();
        bildirim.setIcerik(icerik);         
        gozlemcilereBildir(bildirim);
    }
	
}
