package com.proje.ytmProje.pattern.impl;



import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.proje.ytmProje.entity.KayipEsya;
import com.proje.ytmProje.pattern.IEsyaEslesmeStratejisi;

@Component("RENK")
public class RenkMateryalEslesmeStratejisi implements IEsyaEslesmeStratejisi {
    @Override
    public List<KayipEsya> eslesmeBul(KayipEsya yeniEsya, List<KayipEsya> tumEsyalar) {
        String[] kritikKelimeler = {"mavi", "siyah", "deri", "metal", "altın", "gümüş", "kırmızı", "plastik"};
        return tumEsyalar.stream()
                .filter(e -> {
                    for (String kelime : kritikKelimeler) {
                        if (e.getAciklama().toLowerCase().contains(kelime) && 
                            yeniEsya.getAciklama().toLowerCase().contains(kelime)) {
                            return true;
                        }
                    }
                    return false;
                })
                .collect(Collectors.toList());
    }
}