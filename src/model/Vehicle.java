
class Vehicle {

    String targa;
    String marca;
    int annoImmatricolazione;
    double costoGiornaliero;

    Vehicle(String targa, String marca, int annoImmatricolazione, double costoGiornaliero) {
        this.targa = targa;
        this.marca = marca;
        this.annoImmatricolazione = annoImmatricolazione;
        this.costoGiornaliero = costoGiornaliero;
    }

    String getTarga() {
        return targa;
    }

    String getMarca() {
        return marca;
    }

    int getAnnoImmatricolazione() {
        return annoImmatricolazione;
    }

    double getCostoGiornaliero() {
        return costoGiornaliero;
    }

    double calcolaCostoNoleggio(int giorni, double costoGiornaliero) {
        return giorni * costoGiornaliero;
    }

    @Override
    public String toString() {
        return "Targa: " + targa + "\nMarca: " + marca + "\nAnno immatricolazione: " + annoImmatricolazione + "\nCosto giornaliero: " + costoGiornaliero;
    }
}
