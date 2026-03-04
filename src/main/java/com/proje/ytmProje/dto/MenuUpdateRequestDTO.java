package com.proje.ytmProje.dto;


import com.proje.ytmProje.entity.MenuKategori;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


@Data
@NoArgsConstructor
@AllArgsConstructor
public class MenuUpdateRequestDTO {
    private Long id; 
    private String ad;
    private Double fiyat; 
    private MenuKategori kategori;
   
}
