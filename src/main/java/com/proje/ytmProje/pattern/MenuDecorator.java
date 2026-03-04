package com.proje.ytmProje.pattern;


import java.util.List;

import com.proje.ytmProje.dto.MenuRequestDTO;
import com.proje.ytmProje.dto.MenuResponseDTO;
import com.proje.ytmProje.service.IMenuService;



public abstract class MenuDecorator implements IMenuService{

	protected final IMenuService service;

    protected MenuDecorator(IMenuService service) {
        this.service = service;
    }

    @Override
    public List<MenuResponseDTO> menuyuGetir(Long kafeId) {
        return service.menuyuGetir(kafeId);
    }

    @Override
    public MenuResponseDTO menuEkle(MenuRequestDTO dto) {
        return service.menuEkle(dto);
    }
	
}