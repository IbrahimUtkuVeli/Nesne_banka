package com.bank.app.cards;

import java.util.Random;

public class KrediKarti {
    private String kartNumarasi;
    private double limit;
    private double guncelBorc;
    private double kullanilabilirLimit;

    // Constructor
    public KrediKarti(double limit, double guncelBorc) {
        this.kartNumarasi = generateKartNumarasi();
        this.limit = limit;
        this.guncelBorc = guncelBorc;
        this.kullanilabilirLimit = limit - guncelBorc;
    }

    // Rastgele Kart Numarası 
    private String generateKartNumarasi() {
        Random rnd = new Random();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 16; i++) {
            sb.append(rnd.nextInt(10));
        }
        return sb.toString();
    }

    // Get ve Set metotları
    public String getKartNumarasi() { 
    	return kartNumarasi; }
    public void setKartNumarasi(String kartNumarasi) { 
    	this.kartNumarasi = kartNumarasi; }

    public double getLimit() { 
    	return limit; }
    public void setLimit(double limit) { 
        this.limit = limit; 
        this.kullanilabilirLimit = this.limit - this.guncelBorc;
    }

    public double getGuncelBorc() { 
    	return guncelBorc; }
    public void setGuncelBorc(double guncelBorc) { 
        this.guncelBorc = guncelBorc; 
        this.kullanilabilirLimit = this.limit - this.guncelBorc;
    }

    public double getKullanilabilirLimit() { 
    	return kullanilabilirLimit; }
    public void setKullanilabilirLimit(double kullanilabilirLimit) { 
    	this.kullanilabilirLimit = kullanilabilirLimit; }

    // toString metotu
    public String toString() {
        return "Kart No: " + kartNumarasi + ", Limit: " + limit + ", Güncel Borç: " + guncelBorc + ", Kullanılabilir Limit: " + kullanilabilirLimit;
    }
}