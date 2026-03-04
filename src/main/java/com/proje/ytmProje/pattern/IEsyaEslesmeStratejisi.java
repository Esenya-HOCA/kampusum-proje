package com.proje.ytmProje.pattern;


import java.util.List;

import com.proje.ytmProje.entity.KayipEsya;


public interface IEsyaEslesmeStratejisi {
	List<KayipEsya> eslesmeBul(KayipEsya yeniEsya, List<KayipEsya> tumEsyalar);
}
