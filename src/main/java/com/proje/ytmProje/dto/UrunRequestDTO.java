package com.proje.ytmProje.dto;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UrunRequestDTO {
    private String urunAd; 
    private Double fiyat; 
    private String aciklama; 
    private String kategori; // [cite: 108]
    private String fotoUrl; 
    
}
