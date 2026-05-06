package com.bank.app.accounts;

public class YatirimHesabi extends BankaHesabi {
    private String hesapTuru;

    // Constructor
    public YatirimHesabi(double bakiye) {
        super(bakiye);
        this.hesapTuru = "Yatırım";
    }

    // Para ekleme 
    public void paraEkle(double miktar) {  
         this.setBakiye(this.getBakiye() + miktar);
         System.out.println(miktar + " TL hesaba eklendi. Yeni bakiye: " + this.getBakiye());
    }

    // Para çekme 
    public void paraCek(double miktar) {
        if (this.getBakiye() >= miktar) {
            this.setBakiye(this.getBakiye() - miktar);
            System.out.println(miktar + " TL hesaptan çekildi. Kalan bakiye: " + this.getBakiye());
        } 
        else {
            System.out.println("Yetersiz bakiye! Çekim işlemi gerçekleştirilemedi.");
        }
    }
    
    
    // get metotu
    public String getHesapTuru() { 
    	return hesapTuru; }
    // set metotu
    public void setHesapTuru(String hesapTuru) { 
    	this.hesapTuru = hesapTuru; }

    // toString metotu
    public String toString() {
        return super.toString() + ", Hesap Türü: " + hesapTuru;
    }
}