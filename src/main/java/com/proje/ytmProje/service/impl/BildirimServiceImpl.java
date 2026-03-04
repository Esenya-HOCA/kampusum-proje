package com.proje.ytmProje.service.impl;


import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.proje.ytmProje.dto.BildirimRequestDTO;
import com.proje.ytmProje.dto.BildirimResponseDTO;
import com.proje.ytmProje.entity.Bildirim;
import com.proje.ytmProje.entity.Kullanici;
import com.proje.ytmProje.pattern.impl.BildirimMerkezi;
import com.proje.ytmProje.pattern.impl.EmailObserver;
import com.proje.ytmProje.pattern.impl.SMSObserver;
import com.proje.ytmProje.repository.BildirimRepository;
import com.proje.ytmProje.repository.KullaniciRepository;
import com.proje.ytmProje.service.IBildirimService;

import jakarta.annotation.PostConstruct;
import java.time.LocalDateTime;
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class BildirimServiceImpl implements IBildirimService {

    private final BildirimRepository bildirimRepo;
    private final KullaniciRepository kullaniciRepo;
    private final BildirimMerkezi bildirimMerkezi;
    private final EmailObserver emailGozlemcisi;
    private final SMSObserver smsGozlemcisi;

    @PostConstruct
    public void initObservers() {
        bildirimMerkezi.gozlemciEkle(emailGozlemcisi);
        bildirimMerkezi.gozlemciEkle(smsGozlemcisi);
    }

    @Override
    @Transactional
    public BildirimResponseDTO bildirimOlustur(BildirimRequestDTO istek) {
        Kullanici alici = kullaniciRepo.findById(istek.getAliciId())
                .orElseThrow(() -> new RuntimeException("Kullanıcı bulunamadı"));

        Bildirim bildirim = new Bildirim();
        bildirim.setAlici(alici);
        bildirim.setIcerik(istek.getIcerik());
        bildirim.setTur(istek.getTur());
        bildirim.setIlgiliVarlikId(istek.getIlgiliVarlikId());
        bildirim.setOkundu(false);
        bildirim.setGonderimZamani(LocalDateTime.now());

        Bildirim kaydedilen = bildirimRepo.save(bildirim);
        bildirimMerkezi.gozlemcilereBildir(kaydedilen);

        return toDTO(kaydedilen);
    }

    @Override
    public List<BildirimResponseDTO> kullaniciBildirimleri(Long kullaniciId) {
        return bildirimRepo.findByAliciIdOrderByGonderimZamaniDesc(kullaniciId)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    public List<BildirimResponseDTO> okunmamisBildirimleriGetir(Long kullaniciId) {
        return bildirimRepo.findByAliciIdAndOkunduFalse(kullaniciId)
                .stream().map(this::toDTO).collect(Collectors.toList());
    }

    @Override
    @Transactional
    public void bildirimOkunduIsaretle(Long bildirimId) {
        Bildirim bildirim = bildirimRepo.findById(bildirimId)
                .orElseThrow(() -> new RuntimeException("Bildirim bulunamadı"));
        bildirim.setOkundu(true);
        bildirimRepo.save(bildirim);
    }

    @Override
    @Transactional
    public void bildirimSil(Long bildirimId) {
        bildirimRepo.deleteById(bildirimId);
    }

    @Override
    @Transactional
    public void tumBildirimleriSil(Long kullaniciId) {
        bildirimRepo.deleteByAliciId(kullaniciId);
    }

    private BildirimResponseDTO toDTO(Bildirim b) {
        return BildirimResponseDTO.builder()
                .id(b.getId())
                .icerik(b.getIcerik())
                .tur(b.getTur().name())
                .okundu(b.isOkundu())
                .ilgiliVarlikId(b.getIlgiliVarlikId())
                .gonderimZamani(b.getGonderimZamani())
                .build();
    }
}
