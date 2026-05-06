package com.bank.app.people;

import com.bank.app.accounts.BankaHesabi;
import com.bank.app.accounts.VadesizHesap;
import com.bank.app.accounts.YatirimHesabi;
import com.bank.app.cards.KrediKarti;

import java.util.ArrayList;
import java.util.Random;

// Musteri sınıfı Kisi sınıfını miras alır
public class Musteri extends Kisi {
    private String musteriNumarasi;
    private ArrayList<BankaHesabi> hesaplar;
    private ArrayList<KrediKarti> krediKartlari;

    // Constructor
    public Musteri(String ad, String soyad, String email, int telefonNumarasi) {
        super(ad, soyad, email, telefonNumarasi);
        this.musteriNumarasi = generateMusteriNo();
        this.hesaplar = new ArrayList<>();
        this.krediKartlari = new ArrayList<>();
    }

    // Rastgele Müşteri ID 
    private String generateMusteriNo() {
        Random random = new Random();
        return "Musteri" + random.nextInt(10000);
    }

    // Hesap ekleme 
    public void hesapEkle(String hesapTuru) {
        BankaHesabi yeniHesap;
        if (hesapTuru.equals("Vadesiz")) {
            yeniHesap = new VadesizHesap(0.0);
            hesaplar.add(yeniHesap);
            System.out.println("Vadesiz hesap açıldı. IBAN: " + yeniHesap.getIban());
        } 
        else if (hesapTuru.equals("Yatırım")) {
            yeniHesap = new YatirimHesabi(0.0);
            hesaplar.add(yeniHesap);
            System.out.println("Yatırım hesabı açıldı. IBAN: " + yeniHesap.getIban());
        } 
        else {
            System.out.println("Geçersiz hesap türü.");
        }
    }

    // Kredi kartı oluşturma 
    public void krediKartiEkle(double limit) {
        KrediKarti yeniKart = new KrediKarti(limit, 0.0);
        krediKartlari.add(yeniKart);
        System.out.println("Kredi kartı tanımlandı. Kart No: " + yeniKart.getKartNumarasi());
    }

    // Hesap silme
    public void hesapSil(BankaHesabi hesap) {
        if (hesap.getBakiye() > 0) {
            System.out.println("Lütfen öncelikle bakiyenizi başka bir hesaba aktarınız.");
        } 
        else {
            hesaplar.remove(hesap);
            System.out.println("Hesap başarıyla silindi. IBAN: " + hesap.getIban());
        }
    }

    // Kredi kartı silme
    public void krediKartiSil(KrediKarti kart) {
        if (kart.getGuncelBorc() > 0) {
            System.out.println("lütfen öncelikle borç ödemesi yapınız.");
        } 
        else {
            krediKartlari.remove(kart);
            System.out.println("Kredi kartı başarıyla silindi. Kart No: " + kart.getKartNumarasi());
        }
    }

    // Get metotları
    public String getMusteriNumarasi() { 
    	return musteriNumarasi; }
    public ArrayList<BankaHesabi> getHesaplar() { 
    	return hesaplar; }
    public ArrayList<KrediKarti> getKrediKartlari() { 
    	return krediKartlari; }
    
    // Set metotları
    public void setMusteriNumarasi(String musteriNumarasi) { 
    	this.musteriNumarasi = musteriNumarasi; }    
    public void setHesaplar(ArrayList<BankaHesabi> hesaplar) { 
    	this.hesaplar = hesaplar; }
    public void setKrediKartlari(ArrayList<KrediKarti> krediKartlari) { 
    	this.krediKartlari = krediKartlari; }

    // toString metodu
    public String toString() {
        return super.toString() + ", Müşteri No: " + musteriNumarasi;
    }
}