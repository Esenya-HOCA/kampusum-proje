package com.proje.ytmProje.pattern.impl;


import org.springframework.stereotype.Component;

import com.proje.ytmProje.pattern.MesajFiltre;


@Component
public class GuvenlikFiltresi extends MesajFiltre{
	
	@Override
    public boolean uygunMu(String icerik) {
        if (icerik.contains("kötü_söz") || icerik.contains("spam_link")) return false;
        return (sonraki == null) || sonraki.uygunMu(icerik);
    }
	
}