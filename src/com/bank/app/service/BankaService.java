package com.bank.app.service;

import com.bank.app.people.Musteri;

// Service sınıfı
public class BankaService {
    
    // Bilgileri yazdıran metot
    public void musteriBilgileriniGoster(Musteri musteri) {
        System.out.println("MÜŞTERİ BİLGİLERİ");
        System.out.println(musteri.toString());
        System.out.println("Sahip Olduğu Hesap Sayısı: " + musteri.getHesaplar().size());
        System.out.println("Sahip Olduğu Kredi Kartı Sayısı: " + musteri.getKrediKartlari().size());
    }
}