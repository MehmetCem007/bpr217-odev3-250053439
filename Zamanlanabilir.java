package cihaz;

public interface Zamanlanabilir {
    void zamanla(int dakika);
    int getKalanDakika();

    default String zamanlayiciDurumu() {
        int kalan = getKalanDakika();
        if (kalan == 0) {
            return "Zamanlayıcı kurulu değil";
        }
        return kalan + " dk sonra kapanacak";
    }
}
