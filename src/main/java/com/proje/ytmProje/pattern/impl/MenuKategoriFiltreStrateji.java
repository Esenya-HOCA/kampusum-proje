package com.proje.ytmProje.pattern.impl;

import com.proje.ytmProje.dto.MenuResponseDTO;
import com.proje.ytmProje.entity.MenuKategori;
import com.proje.ytmProje.pattern.IMenuFiltreStrateji;

public class MenuKategoriFiltreStrateji implements IMenuFiltreStrateji {

    private final MenuKategori kategori;

    public MenuKategoriFiltreStrateji(MenuKategori kategori) {
        this.kategori = kategori;
    }

    @Override
    public boolean filtrele(MenuResponseDTO menu) {
        return menu.getKategori().equals(kategori.name());
    }

}
