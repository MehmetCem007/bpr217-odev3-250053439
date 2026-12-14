package cihaz;

import hata.CihazKapaliException;
import hata.GecersizDegerException;

public class Klima extends Cihaz implements SicaklikAyarlanabilir {
    private int sicaklik;

    public Klima(String seriNo, String ad, String oda, int gucWatt) {
        super(seriNo, ad, oda, gucWatt);
        this.sicaklik = 24;
    }

    public Klima(String seriNo, String ad, int gucWatt) {
        super(seriNo, ad, gucWatt);
        this.sicaklik = 24;
    }

    @Override
    public void sicaklikAyarla(int derece) throws CihazKapaliException {
        if (!acikMi()) {
            throw new CihazKapaliException(getSeriNo() + " " + getAd() + ": Cihaz kapalıyken sıcaklık ayarlanamaz.");
        }
        if (derece < 16 || derece > 30) {
            throw new GecersizDegerException(getSeriNo() + " " + getAd() + ": " + derece + " derece geçersiz, aralık 16-30 olmalıdır.");
        }
        this.sicaklik = derece;
    }

    @Override
    public int getSicaklik() {
        return sicaklik;
    }

    @Override
    public String toString() {
        return super.toString() + " | Sıcaklık: " + sicaklik + "°C";
    }
}