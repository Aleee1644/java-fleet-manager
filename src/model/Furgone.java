//furgone

class Furgone extends Vehicle {

    double capacitaCaricoKg;

    Furgone(String targa, String marca, int annoImmatricolazione, double costoGiornaliero, double capacitaCaricoKg) {
        super(targa, marca, annoImmatricolazione, costoGiornaliero);
        this.capacitaCaricoKg = capacitaCaricoKg;
    }

    double getCapacitaCaricoKg() {
        return capacitaCaricoKg;
    }

    @Override
    double calcolaCostoNoleggio(int giorni, double costoGiornaliero) {
        double base = super.calcolaCostoNoleggio(giorni, costoGiornaliero);
        return base + (capacitaCaricoKg * 0.05);
    }

    @Override
    public String toString() {
        return super.toString() + "\nCapacita carico (kg): " + capacitaCaricoKg;
    }
}
