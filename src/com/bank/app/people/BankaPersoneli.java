package com.bank.app.people;

import java.util.ArrayList;
import java.util.Random;

// BankaPersoneli Kisi sınıfını miras alır
public class BankaPersoneli extends Kisi {
    private String personelID;
    private ArrayList<Musteri> musteriler;

    // Constructor
    public BankaPersoneli(String ad, String soyad, String email, int telefonNumarasi) {
        super(ad, soyad, email, telefonNumarasi);
        this.personelID = generatePersonelID(); // ID metodu ile gelen ID
        this.musteriler = new ArrayList<>(); // Müşterilerin listesi
    }

    // Rastgele personel ID metodu
    private String generatePersonelID() {
        Random random = new Random();
        return "Personel" + random.nextInt(10000);
    }
    
    // Personele müşteri ekleme
    public void musteriEkle(Musteri musteri) {
        this.musteriler.add(musteri);
    }

    // Get metodları
    public String getPersonelID() { 
    	return personelID; }
    public ArrayList<Musteri> getMusteriler() { 
    	return musteriler; }
    
    // Set metodları
    public void setPersonelID(String personelID) { 
    	this.personelID = personelID; }
    public void setMusteriler(ArrayList<Musteri> musteriler) { 
    	this.musteriler = musteriler; }

    // Müşterilerini de döndüren toString metodu 
    public String toString() {
        String personelBilgisi = super.toString() + "\nPersonel ID: " + personelID + "\nSorumlu Olduğu Müşteriler:\n";
        
        if (musteriler.isEmpty()) {
            personelBilgisi += " - Henüz atanmış müşteri bulunmamaktadır.";
        } 
        else {
            for (Musteri m : musteriler) {
                personelBilgisi += " - " + m.getAd() + " " + m.getSoyad() + "\n";
            }
        }
        
        return personelBilgisi;
    }
}
