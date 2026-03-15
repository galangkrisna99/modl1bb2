package modul1.bab2;

public class RasionalDemo {
    public static void main(String[] args) {
        Rasional R1 = new Rasional(1, 2);
        Rasional R2 = new Rasional(1, 3);

        System.out.print("R1 : "); R1.cetak();
        System.out.print("R2 : "); R2.cetak();

        // Testing Operator Perbandingan (Soal 2)
        System.out.println("R1 < R2  : " + R1.lessThan(R2));
        System.out.println("R1 >= R2 : " + R1.moreThanOrEqual(R2));

        // Testing Operator Aritmatika (Soal 4)
        System.out.print("\nSetelah R1 * R2 : ");
        R1.multiply(R2);
        R1.Sederhana();
        R1.cetak();

        System.out.print("Setelah R1 / R2 : ");
        R1.divide(R2);
        R1.Sederhana();
        R1.cetak();
    }    
}
