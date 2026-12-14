package cihaz;

import hata.GecersizDegerException;
import java.util.Objects;

public abstract class Cihaz implements Comparable<Cihaz> {
    private final String seriNo;
    private final String ad;
    private final String oda;
    private final int gucWatt;
    private boolean acik;

    private static int olusturulanCihazSayisi = 0;
    public static final int AZAMI_TOPLAM_GUC = 3500;

    public Cihaz(String seriNo, String ad, String oda, int gucWatt) {
        if (!seriNoGecerliMi(seriNo)) {
            throw new GecersizDegerException(seriNo + " Cihaz: Seri numarası geçersiz, AE-XXXX (4 rakam) biçiminde olmalıdır.");
        }
        if (gucWatt < 1 || gucWatt > 3000) {
            throw new GecersizDegerException(seriNo + " " + ad + ": " + gucWatt + " W geçersiz, güç aralığı 1-3000 W olmalıdır.");
        }
        if (ad == null || ad.trim().isEmpty()) {
            throw new GecersizDegerException(seriNo + " Cihaz: Cihaz adı boş olamaz.");
        }
        if (oda == null || oda.trim().isEmpty()) {
            throw new GecersizDegerException(seriNo + " " + ad + ": Oda adı boş olamaz.");
        }

        this.seriNo = seriNo;
        this.ad = ad;
        this.oda = oda;
        this.gucWatt = gucWatt;
        this.acik = false;

        olusturulanCihazSayisi++;
    }

    public Cihaz(String seriNo, String ad, int gucWatt) {
        this(seriNo, ad, "Salon", gucWatt);
    }

    private boolean seriNoGecerliMi(String seriNo) {
        if (seriNo == null || seriNo.length() != 7 || !seriNo.startsWith("AE-")) {
            return false;
        }
        for (int indeks = 3; indeks < 7; indeks++) {
            if (!Character.isDigit(seriNo.charAt(indeks))) {
                return false;
            }
        }
        return true;
    }

    public String getSeriNo() {
        return seriNo;
    }

    public String getAd() {
        return ad;
    }

    public String getOda() {
        return oda;
    }

    public int getGucWatt() {
        return gucWatt;
    }

    public boolean isAcik() {
        return acik;
    }

    public static int getOlusturulanCihazSayisi() {
        return olusturulanCihazSayisi;
    }

    public void ac() {
        this.acik = true;
    }

    public void kapat() {
        this.acik = false;
    }

    public boolean acikMi() {
        return this.acik;
    }

    @Override
    public boolean equals(Object nesne) {
        if (this == nesne) {
            return true;
        }
        if (nesne == null || getClass() != nesne.getClass()) {
            // Farklı alt sınıflar olsa bile seri numarası aynıysa eşit kabul edilebilir mi kontrolü için instanceof Cihaz daha esnektir:
            if (!(nesne instanceof Cihaz)) {
                return false;
            }
        }
        Cihaz digerCihaz = (Cihaz) nesne;
        return Objects.equals(this.seriNo, digerCihaz.seriNo);
    }

    @Override
    public int hashCode() {
        return Objects.hash(seriNo);
    }

    @Override
    public int compareTo(Cihaz digerCihaz) {
        return Integer.compare(this.gucWatt, digerCihaz.gucWatt);
    }

    @Override
    public String toString() {
        String durumMetni = acik ? "Açık" : "Kapalı";
        return "[" + seriNo + "] " + ad + " (" + oda + ") - " + gucWatt + " W - Durum: " + durumMetni;
    }
}