package com.bank.app.accounts;

import java.util.Random;

public class BankaHesabi {
    private String iban;
    protected double bakiye;

    // Constructor
    public BankaHesabi(double bakiye) {
        this.iban = generateIban();
        this.bakiye = bakiye;
    }

    // Rastgele IBAN 
    private String generateIban() {
        String yeniIban = "TR"; 
        for (int i = 0; i < 24; i++) {
            int rastgeleRakam = (int)(Math.random() * 10);
            yeniIban = yeniIban + rastgeleRakam; 
        }
        
        return yeniIban;
    }

    // Get metotları
    public String getIban() { 
    	return iban; }
    public double getBakiye() { 
    	return bakiye; }
    
    // Set metotları
    public void setIban(String iban) { 
    	this.iban = iban; }
    public void setBakiye(double bakiye) { 
    	this.bakiye = bakiye; }

    // toString metotu
    public String toString() {
        return "IBAN: " + iban + ", Bakiye: " + bakiye;
    }
}