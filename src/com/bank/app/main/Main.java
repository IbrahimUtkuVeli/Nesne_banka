package com.bank.app.main;

import com.bank.app.accounts.BankaHesabi;
import com.bank.app.accounts.VadesizHesap;
import com.bank.app.accounts.YatirimHesabi;
import com.bank.app.cards.KrediKarti;
import com.bank.app.people.Musteri;
import com.bank.app.service.BankaService;

public class Main {
    public static void main(String[] args) {
        BankaService bankaService = new BankaService();

        // Müşteri oluşturma
        Musteri musteri1 = new Musteri("Utku", "Veli", "utku@gmail.com", 53149635);
        System.out.println("Yeni Müşteri Oluşturuldu: " + musteri1.getAd() + " " + musteri1.getSoyad());

        // Müşteriye hesap açma
        musteri1.hesapEkle("Vadesiz");
        musteri1.hesapEkle("Yatırım");

        // Hesapları değişkene alma
        VadesizHesap utkuVadesiz = (VadesizHesap) musteri1.getHesaplar().get(0);
        YatirimHesabi utkuYatirim = (YatirimHesabi) musteri1.getHesaplar().get(1);

        // Para yatırma
        System.out.println("\nPara Yatırma İşlemi");
        utkuYatirim.paraEkle(5000.0);
        utkuVadesiz.setBakiye(2000.0);
        System.out.println("Vadesiz hesap güncel bakiye: " + utkuVadesiz.getBakiye());

        // Para transferi
        System.out.println("\nPara Transferi İşlemi");
        utkuVadesiz.paraTransferi(utkuYatirim, utkuVadesiz, 500.0);
        System.out.println("Transfer Sonrası Vadesiz Bakiye: " + utkuVadesiz.getBakiye());
        System.out.println("Transfer Sonrası Yatırım Bakiye: " + utkuYatirim.getBakiye());

        // Kredi kartı tanımlama
        System.out.println("\nKredi Kartı İşlemleri");
        musteri1.krediKartiEkle(10000.0);
        KrediKarti utkuKart = musteri1.getKrediKartlari().get(0);
        
        // Harcama yapılması
        utkuKart.setGuncelBorc(1500.0);
        System.out.println("Harcama Sonrası " + utkuKart.toString());

        // Kredi kartı borcu ödeme
        utkuVadesiz.krediKartiBorcOdeme(utkuKart, 1000.0);
        System.out.println("Ödeme Sonrası Kredi Kartı Güncel Borç: " + utkuKart.getGuncelBorc());
        System.out.println("Ödeme Sonrası Vadesiz Hesap Bakiye: " + utkuVadesiz.getBakiye());

        // Hesap silme
        System.out.println("\nHesap ve Kart Silme İşlemleri");
        
        // Bakiye varken hesap silme
        musteri1.hesapSil(utkuVadesiz); 
        
        // Bakiyeyi sıfırlayıp tekrar silme
        utkuVadesiz.setBakiye(0); 
        musteri1.hesapSil(utkuVadesiz);

        // Borç varken kartı silme
        musteri1.krediKartiSil(utkuKart);

        // Borcu sıfırlayıp tekrar kartı silme
        utkuKart.setGuncelBorc(0);
        musteri1.krediKartiSil(utkuKart);

        // Müşteri özetini görme
        System.out.println();
        bankaService.musteriBilgileriniGoster(musteri1);
    }
}