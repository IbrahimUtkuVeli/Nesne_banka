package com.bank.app.accounts;

import com.bank.app.cards.KrediKarti;

public class VadesizHesap extends BankaHesabi {
    private String hesapTuru;

    // Constructor
    public VadesizHesap(double bakiye) {
        super(bakiye);
        this.hesapTuru = "Vadesiz";
    }

    // Para transferi 
    public void paraTransferi(BankaHesabi aliciHesap, BankaHesabi gonderenHesap, double miktar) {
        if (gonderenHesap.getBakiye() >= miktar) {
            gonderenHesap.setBakiye(gonderenHesap.getBakiye() - miktar);
            aliciHesap.setBakiye(aliciHesap.getBakiye() + miktar);
            System.out.println(miktar + " TL başarıyla transfer edildi. Alıcı IBAN: " + aliciHesap.getIban());
        } 
        else {
            System.out.println("Yetersiz bakiye.");
        }
    }

    // Borç ödemee 
    public void krediKartiBorcOdeme(KrediKarti kart, double miktar) {
        if (this.getBakiye() >= miktar) {
            this.setBakiye(this.getBakiye() - miktar);
            kart.setGuncelBorc(kart.getGuncelBorc() - miktar);
            kart.setKullanilabilirLimit(kart.getKullanilabilirLimit() + miktar);
            System.out.println(miktar + " TL borç ödendi.");
        } 
        else {
            System.out.println("Yetersiz bakiye.");
        }
    }
    
    // Get metodu
    public String getHesapTuru() { 
    	return hesapTuru; }
    
    // Set metotu
    public void setHesapTuru(String hesapTuru) { 
    	this.hesapTuru = hesapTuru; }

    // toString metodu
    public String toString() {
        return super.toString() + ", Hesap Türü: " + hesapTuru;
    }
}