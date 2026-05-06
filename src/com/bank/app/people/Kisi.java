package com.bank.app.people;

// Kişi sınıfı 
public class Kisi {
    private String ad;
    private String soyad;
    private String email;
    private int telefonNumarasi; 

    // Kişi Sınıfı Constructorı
    public Kisi(String ad, String soyad, String email, int telefonNumarasi) {
        this.ad = ad;
        this.soyad = soyad;
        this.email = email;
        this.telefonNumarasi = telefonNumarasi;
    }

    // Get metodları
    public String getAd() {
    	return ad; }
    public String getSoyad() {
    	return soyad; }
    public String getEmail() {
    	return email; }
    public int getTelefonNumarasi() { 
    	return telefonNumarasi; }
    
    // Set metodları
    public void setAd(String ad) { 
    	this.ad = ad; }
    public void setSoyad(String soyad) { 
    	this.soyad = soyad; }
    public void setEmail(String email) { 
    	this.email = email; }
    public void setTelefonNumarasi(int telefonNumarasi) { 
    	this.telefonNumarasi = telefonNumarasi; }

    // toString metodu
    public String toString() {
        return "Ad: " + ad + "\nSoyad: " + soyad + "\nEmail: " + email + "\nTelefon: " + telefonNumarasi;
    }
}