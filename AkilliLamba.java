package cihaz;

import hata.GecersizDegerException;

public class AkilliLamba extends Cihaz {
    private int parlaklik;

    public AkilliLamba(String seriNo, String ad, String oda, int gucWatt) {
        super(seriNo, ad, oda, gucWatt);
        this.parlaklik = 50;
    }

    public AkilliLamba(String seriNo, String ad, int gucWatt) {
        super(seriNo, ad, gucWatt);
        this.parlaklik = 50;
    }

    public int getParlaklik() {
        return parlaklik;
    }

    public void setParlaklik(int parlaklik) {
        if (parlaklik < 0 || parlaklik > 100) {
            throw new GecersizDegerException(getSeriNo() + " " + getAd() + ": " + parlaklik + " parlaklık geçersiz, aralık 0-100 olmalıdır.");
        }
        this.parlaklik = parlaklik;
    }

    @Override
    public String toString() {
        return super.toString() + " | Parlaklık: %" + parlaklik;
    }
}
