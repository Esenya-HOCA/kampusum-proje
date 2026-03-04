package com.proje.ytmProje.dto;


import lombok.NoArgsConstructor;

import com.proje.ytmProje.entity.MenuKategori;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class MenuRequestDTO {
    private String ad; 
    private Double fiyat; 
    private MenuKategori kategori;
    private Long kafeId; 
}