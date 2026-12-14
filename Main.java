import cihaz.*;
import hata.AsiriYukException;
import hata.CihazKapaliException;
import hata.GecersizDegerException;

void main() {
    // 1. Programın ilk satırı
    IO.println("BPR217 Ödev 3 | Mehmet Cem Erkan | 250053439");
    IO.println("------------------------------------------------------------");

    EvYoneticisi evYoneticisi = new EvYoneticisi();

    // 2. Her türden en az bir, toplam 6 cihaz oluşturma ve ekleme (Toplam güç > 3500 W)
    // Kısa yapıcı (3 parametreli) en az bir kez kullanılıyor:
    AkilliLamba salonLambasi = new AkilliLamba("AE-1001", "Tavan Lambası", 45);
    AkilliLamba yatakOdasiLambasi = new AkilliLamba("AE-1002", "Abajur", "Yatak Odası", 20);
    Klima salonKlimasi = new Klima("AE-2001", "Inverter Klima", 1450);
    CamasirMakinesi camasirMakinesi = new CamasirMakinesi("AE-3001", "Çamaşır Makinesi", "Banyo", 1100);
    Firin ankastreFirin = new Firin("AE-4001", "Ankastre Fırın", "Mutfak", 1800);
    Klima calismaOdasiKlimasi = new Klima("AE-2002", "Duvar Tipi Klima", "Çalışma Odası", 950);

    camasirMakinesi.zamanla(45);

    evYoneticisi.cihazEkle(salonLambasi);
    evYoneticisi.cihazEkle(yatakOdasiLambasi);
    evYoneticisi.cihazEkle(salonKlimasi);
    evYoneticisi.cihazEkle(camasirMakinesi);
    evYoneticisi.cihazEkle(ankastreFirin);
    evYoneticisi.cihazEkle(calismaOdasiKlimasi);

    IO.println("[Adım 2] Oluşturulan toplam cihaz sayısı: " + Cihaz.getOlusturulanCihazSayisi());

    // 3. Aynı seri numaralı ikinci cihazı ekleme denemesi, == ve equals karşılaştırması
    IO.println("\n[Adım 3] Aynı seri numaralı cihaz ekleme ve eşitlik testi:");
    AkilliLamba kopyaSeriNoluLamba = new AkilliLamba("AE-1001", "Yedek Lamba", "Koridor", 30);
    try {
        evYoneticisi.cihazEkle(kopyaSeriNoluLamba);
    } catch (IllegalArgumentException hata) {
        IO.println("  Yakalanan Hata: " + hata.getMessage());
    }
    IO.println("  Referans eşitliği (salonLambasi == kopyaSeriNoluLamba): " + (salonLambasi == kopyaSeriNoluLamba));
    IO.println("  Mantıksal eşitlik (salonLambasi.equals(kopyaSeriNoluLamba)): " + salonLambasi.equals(kopyaSeriNoluLamba));

    // 4. Cihazları sırayla açma ve AsiriYukException kontrolü
    IO.println("\n[Adım 4] Cihazları sırayla açma ve güç sınırı kontrolü:");
    String[] acilacakSeriNolar = {"AE-1001", "AE-1002", "AE-2001", "AE-3001", "AE-4001", "AE-2002"};
    for (String seriNo : acilacakSeriNolar) {
        try {
            evYoneticisi.cihazAc(seriNo);
            IO.println("  " + seriNo + " açıldı. Güncel toplam güç: " + evYoneticisi.acikCihazlarinToplamGucu() + " W");
        } catch (AsiriYukException hata) {
            IO.println("  Aşırı Yük Engellendi -> " + hata.getMessage());
        }
    }

    // 5. Klimayı kapatıp sıcaklık ayarlama (try-catch-finally) ve açıp tekrar deneme
    IO.println("\n[Adım 5] Kapalı ve açık klimada sıcaklık ayarı (try-catch-finally):");
    salonKlimasi.kapat();
    try {
        salonKlimasi.sicaklikAyarla(21);
        IO.println("  Klima sıcaklığı 21°C olarak ayarlandı.");
    } catch (CihazKapaliException hata) {
        IO.println("  Yakalanan Hata: " + hata.getMessage());
    } finally {
        IO.println("  İşlem günlüğe yazıldı.");
    }

    try {
        evYoneticisi.cihazAc("AE-2001");
        salonKlimasi.sicaklikAyarla(21);
        IO.println("  Klima açıldı ve sıcaklığı " + salonKlimasi.getSicaklik() + "°C olarak ayarlandı.");
    } catch (AsiriYukException | CihazKapaliException hata) {
        IO.println("  Yakalanan Hata: " + hata.getMessage());
    } finally {
        IO.println("  İşlem günlüğe yazıldı.");
    }

    // 6. Geçersiz parlaklık değeri verme ve GecersizDegerException yakalama
    IO.println("\n[Adım 6] Geçersiz parlaklık değeri testi:");
    try {
        salonLambasi.setParlaklik(135);
    } catch (GecersizDegerException hata) {
        IO.println("  Yakalanan Hata: " + hata.getMessage());
    }

    // 7. SicaklikAyarlanabilir dizisi ile polimorfik döngü
    IO.println("\n[Adım 7] SicaklikAyarlanabilir cihazların döngü ile ayarlanması:");
    SicaklikAyarlanabilir[] sicaklikCihazlari = {salonKlimasi, ankastreFirin};
    int[] hedefSicakliklar = {23, 200};
    for (int indeks = 0; indeks < sicaklikCihazlari.length; indeks++) {
        try {
            sicaklikCihazlari[indeks].sicaklikAyarla(hedefSicakliklar[indeks]);
            IO.println("  Sıcaklık güncellendi -> " + sicaklikCihazlari[indeks]);
        } catch (CihazKapaliException hata) {
            IO.println("  Sıcaklık ayarlanamadı -> " + hata.getMessage());
        }
    }

    // 8. Cihazları güce göre küçükten büyüğe sıralı yazdırma
    IO.println("\n[Adım 8] Cihazların güce göre sıralı listesi (küçükten büyüğe):");
    evYoneticisi.gucuneGoreSiraliYazdir();
}
