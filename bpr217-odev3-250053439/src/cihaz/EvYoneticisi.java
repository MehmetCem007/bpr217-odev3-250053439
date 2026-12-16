package cihaz;

import hata.AsiriYukException;
import java.util.Arrays;

public class EvYoneticisi {
    private final Cihaz[] cihazlar;
    private int cihazSayisi;

    public EvYoneticisi() {
        this.cihazlar = new Cihaz[20];
        this.cihazSayisi = 0;
    }

    public void cihazEkle(Cihaz yeniCihaz) {
        if (yeniCihaz == null) {
            throw new IllegalArgumentException("Eklenecek cihaz null olamaz.");
        }
        if (cihazSayisi >= cihazlar.length) {
            throw new IllegalArgumentException("Cihaz kapasitesi (20) dolu olduğu için " + yeniCihaz.getSeriNo() + " eklenemedi.");
        }
        for (int indeks = 0; indeks < cihazSayisi; indeks++) {
            if (cihazlar[indeks].equals(yeniCihaz)) {
                throw new IllegalArgumentException(yeniCihaz.getSeriNo() + " seri numaralı cihaz sistemde zaten kayıtlı.");
            }
        }
        cihazlar[cihazSayisi] = yeniCihaz;
        cihazSayisi++;
    }

    public void cihazAc(String seriNo) throws AsiriYukException {
        Cihaz hedefCihaz = null;
        for (int indeks = 0; indeks < cihazSayisi; indeks++) {
            if (cihazlar[indeks].getSeriNo().equals(seriNo)) {
                hedefCihaz = cihazlar[indeks];
                break;
            }
        }

        if (hedefCihaz == null) {
            throw new IllegalArgumentException(seriNo + " seri numaralı cihaz bulunamadı.");
        }

        if (hedefCihaz.acikMi()) {
            return;
        }

        int mevcutToplamGuc = acikCihazlarinToplamGucu();
        if (mevcutToplamGuc + hedefCihaz.getGucWatt() > Cihaz.AZAMI_TOPLAM_GUC) {
            throw new AsiriYukException(
                    hedefCihaz.getSeriNo() + " " + hedefCihaz.getAd() + " (" + hedefCihaz.getGucWatt() + " W) açılamadı: " +
                            "Mevcut yük " + mevcutToplamGuc + " W ile azami sınır (" + Cihaz.AZAMI_TOPLAM_GUC + " W) aşılıyor."
            );
        }

        hedefCihaz.ac();
    }

    public int acikCihazlarinToplamGucu() {
        int toplamGuc = 0;
        for (int indeks = 0; indeks < cihazSayisi; indeks++) {
            if (cihazlar[indeks].acikMi()) {
                toplamGuc += cihazlar[indeks].getGucWatt();
            }
        }
        return toplamGuc;
    }

    public void gucuneGoreSiraliYazdir() {
        Cihaz[] siraliKopya = Arrays.copyOf(cihazlar, cihazSayisi);
        Arrays.sort(siraliKopya);
        for (Cihaz cihaz : siraliKopya) {
            System.out.println("  " + cihaz);
        }
    }

    public void sicaklikAyarlanabilenleriYazdir() {
        for (int indeks = 0; indeks < cihazSayisi; indeks++) {
            if (cihazlar[indeks] instanceof SicaklikAyarlanabilir) {
                System.out.println("  " + cihazlar[indeks]);
            }
        }
    }
}
