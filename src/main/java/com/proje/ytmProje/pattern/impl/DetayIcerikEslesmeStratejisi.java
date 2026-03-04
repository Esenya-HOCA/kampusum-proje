package com.proje.ytmProje.pattern.impl;


import java.util.List;
import java.util.stream.Collectors;

import com.proje.ytmProje.entity.KayipEsya;
import com.proje.ytmProje.pattern.IEsyaEslesmeStratejisi;

public class DetayIcerikEslesmeStratejisi implements IEsyaEslesmeStratejisi {

    @Override
    public List<KayipEsya> eslesmeBul(KayipEsya yeniEsya, List<KayipEsya> tumEsyalar) {
        return tumEsyalar.stream()
                .filter(e -> e.getAciklama() != null && 
                             e.getAciklama().toLowerCase().contains(yeniEsya.getAciklama().toLowerCase()))
                .collect(Collectors.toList());
    }
}
