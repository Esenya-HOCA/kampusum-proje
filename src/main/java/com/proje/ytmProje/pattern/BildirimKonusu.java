package com.proje.ytmProje.pattern;

import com.proje.ytmProje.entity.Bildirim;

public interface BildirimKonusu {
	void gozlemciEkle(IObserver gozlemci);
    void gozlemciCikar(IObserver gozlemci);
    void gozlemcilereBildir(Bildirim bildirim);
}
