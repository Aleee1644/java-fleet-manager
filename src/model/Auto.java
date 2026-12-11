//auto

class Auto extends Vehicle {

    int numeroPosti;

    Auto(String targa, String marca, int annoImmatricolazione, double costoGiornaliero, int numeroPosti) {
        super(targa, marca, annoImmatricolazione, costoGiornaliero);
        this.numeroPosti = numeroPosti;
    }

    int getNumeroPosti() {
        return numeroPosti;
    }

    @Override
    double calcolaCostoNoleggio(int giorni, double costoGiornaliero) {
        double totale = super.calcolaCostoNoleggio(giorni, costoGiornaliero);
        if (numeroPosti > 5) {
            totale += 10.00;
        }
        return totale;
    }

    @Override
    public String toString() {
        return super.toString() + "\nNumero posti: " + numeroPosti;
    }
}
