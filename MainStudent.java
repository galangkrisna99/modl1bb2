import java.util.Scanner;   

/*  GEDE GALANG KRISNA SUMARCANA 
    255150700111026
    TI-A
*/

public class MainStudent {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan jumlah siswa: ");
        int jumlah = input.nextInt();
        input.nextLine(); 

        Student[] daftarSiswa = new Student[jumlah];

        for (int i = 0; i < jumlah; i++) {
            System.out.println("\n--- Data siswa ke-" + (i + 1) + "---");

            System.out.print("Nama: ");
            String nama = input.nextLine();

            System.out.print("Alamat: ");
            String alamat = input.nextLine();

            System.out.print("Umur: ");
            int umur = input.nextInt();
            input.nextLine();

            System.out.print("Nilai Matematika: ");
            double math = input.nextDouble();
            input.nextLine();

            System.out.print("Nilai Bahasa Inggris: ");
            double english = input.nextDouble();
            input.nextLine();

            System.out.print("Nilai IPA: ");
            double sci = input.nextDouble();
            input.nextLine();

            daftarSiswa[i] = new Student(nama, alamat, umur, math, english, sci);
        }

            System.out.println("\n====== Informasi Siswa ======");
            for (int i = 0; i < daftarSiswa.length; i++) {
                if (daftarSiswa[i] != null) {
                    daftarSiswa[i].displayMessage();
                }
            }
            input.close();
        }
    }


