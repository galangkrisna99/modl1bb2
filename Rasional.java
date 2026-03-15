package modul1.bab2;

public class Rasional {
   private int pembilang, penyebut;

    public Rasional() {
        pembilang = 0;
        penyebut = 0;
    }

    public Rasional(int pbl, int pyb) {
        pembilang = pbl;
        penyebut = pyb;
    }

    public boolean isRasional() {
        return (penyebut != 0);
    }

    // Gede Galang Krisna Sumarcana-255150700111026
    public void Sederhana() {
        int temp, A, B;
        if (penyebut == 0) return;

        A = (pembilang < penyebut) ? penyebut : pembilang;
        B = (pembilang < penyebut) ? pembilang : penyebut;

        // Implementasi menggunakan FOR
        for (; B != 0; ) {
            temp = A % B;
            A = B;
            B = temp;
        }

        pembilang /= A;
        penyebut /= A;
    }

    public double Cast() {
        return (penyebut == 0.0) ? 0.0 : (double) pembilang / (double) penyebut;
    }

    // Method Perbandingan
    public boolean moreThan(Rasional A) {
        return (pembilang * A.penyebut > penyebut * A.pembilang);
    }

    
    public boolean lessThan(Rasional A) {
        return (pembilang * A.penyebut < penyebut * A.pembilang);
    }

    public boolean lessThanOrEqual(Rasional A) {
        return (pembilang * A.penyebut <= penyebut * A.pembilang);
    }

    public boolean moreThanOrEqual(Rasional A) {
        return (pembilang * A.penyebut >= penyebut * A.pembilang);
    }

    
    public void subtract(Rasional A) {
        pembilang = (pembilang * A.penyebut) - (penyebut * A.pembilang);
        penyebut *= A.penyebut;
    }

    public void multiply(Rasional A) {
        pembilang *= A.pembilang;
        penyebut *= A.penyebut;
    }

    public void divide(Rasional A) {
        pembilang *= A.penyebut;
        penyebut *= A.pembilang;
    }

    public void negasi() {
        pembilang = -pembilang;
    }

    public void unaryPlus(Rasional A) {
        pembilang = (pembilang * A.penyebut) + (penyebut * A.pembilang);
        penyebut *= A.penyebut;
    }

    public void cetak() {
        System.out.println(pembilang + "/" + penyebut);
    }
    
}
