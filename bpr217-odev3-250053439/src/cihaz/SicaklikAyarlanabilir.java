package cihaz;

import hata.CihazKapaliException;

public interface SicaklikAyarlanabilir {
    void sicaklikAyarla(int derece) throws CihazKapaliException;
    int getSicaklik();
}
