package model;

public class Nilai {
    private double uts;
    private double uas;
    private double tugas;
    private double kehadiran;

    public Nilai(double uts, double uas, double tugas, double kehadiran) {
        this.uts = uts;
        this.uas = uas;
        this.tugas = tugas;
        this.kehadiran = kehadiran;
    }

    public double getUTS() {
        return uts;
    }

    public double getUAS() {
        return uas;
    }

    public double getTugas() {
        return tugas;
    }

    public double getKehadiran() {
        return kehadiran;
    }

    public double hitungRataRata() {
        return (kehadiran * 0.10) + (tugas * 0.20) + (uts * 0.30) + (uas * 0.40);
    }

    public String grade() {
        double rataRata = hitungRataRata();
        if (rataRata >= 85) {
            return "A (Istimewa)";
        } else if (rataRata >= 70) {
            return "B (Baik)";
        } else if (rataRata >= 55) {
            return "C (Cukup)";
        } else if (rataRata >= 40) {
            return "D (Kurang)";
        } else {
            return "E (Kurang Sekali)";
        }
    }
}
