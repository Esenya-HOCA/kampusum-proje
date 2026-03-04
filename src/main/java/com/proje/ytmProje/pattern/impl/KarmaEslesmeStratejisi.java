package com.proje.ytmProje.pattern.impl;



import java.util.List;
import java.util.stream.Collectors;

import org.springframework.stereotype.Component;

import com.proje.ytmProje.entity.KayipEsya;
import com.proje.ytmProje.pattern.IEsyaEslesmeStratejisi;

@Component("KARMA")
public class KarmaEslesmeStratejisi implements IEsyaEslesmeStratejisi{
    @Override
    public List<KayipEsya> eslesmeBul(KayipEsya yeniEsya, List<KayipEsya> tumEsyalar) {
        return tumEsyalar.stream()
                .filter(e -> e.getAd().equalsIgnoreCase(yeniEsya.getAd()) || 
                             e.getAciklama().equalsIgnoreCase(yeniEsya.getAciklama()))
                .collect(Collectors.toList());
    }
}
