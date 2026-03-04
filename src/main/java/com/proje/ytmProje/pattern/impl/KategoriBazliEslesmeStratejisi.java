package com.proje.ytmProje.pattern.impl;



import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.proje.ytmProje.entity.KayipEsya;
import com.proje.ytmProje.pattern.IEsyaEslesmeStratejisi;

@Component("KATEGORI")
public class KategoriBazliEslesmeStratejisi implements IEsyaEslesmeStratejisi {
    @Override
    public List<KayipEsya> eslesmeBul(KayipEsya yeniEsya, List<KayipEsya> tumEsyalar) {
        String kategori = yeniEsya.getAd().split(" ")[0];
        return tumEsyalar.stream()
                .filter(e -> e.getAd().contains(kategori))
                .collect(Collectors.toList());
    }
}
