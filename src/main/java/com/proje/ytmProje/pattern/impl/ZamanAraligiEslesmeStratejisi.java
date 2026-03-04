package com.proje.ytmProje.pattern.impl;


import java.time.temporal.ChronoUnit;
import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.proje.ytmProje.entity.KayipEsya;
import com.proje.ytmProje.pattern.IEsyaEslesmeStratejisi;

@Component("ZAMAN")
public class ZamanAraligiEslesmeStratejisi implements IEsyaEslesmeStratejisi {
    @Override
    public List<KayipEsya> eslesmeBul(KayipEsya yeniEsya, List<KayipEsya> tumEsyalar) {
        return tumEsyalar.stream()
                .filter(e -> Math.abs(ChronoUnit.DAYS.between(e.getTarih(), yeniEsya.getTarih())) <= 7)
                .filter(e -> e.getAd().equalsIgnoreCase(yeniEsya.getAd()))
                .collect(Collectors.toList());
    }
}