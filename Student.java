public class Student {
    private String name;
    private String address;
    private int age;
    private double mathGrade;
    private double englishGrade;
    private double scienceGrade;

    private static int totalObjects = 0;

    public Student(){
        totalObjects++;
    }

    public Student(String name, String address, int age, double math, double eng, double sci) {
        this.name = name;
        this.address = address;
        this.age = age;
        this.mathGrade = math;
        this.englishGrade = eng;
        this.scienceGrade = sci;
        totalObjects++;
    }

    private double getAverage() {
        return (mathGrade + englishGrade + scienceGrade) / 3.0;
    }

    public boolean statusAkhir() {
        return getAverage() >= 61;
    }

    public void displayMessage() {
        System.out.println("Siswa dengan nama: " + name);
        System.out.println("Alamat: " + address);
        System.out.println("Berumur: " + age + " tahun");
        System.out.println("Mempunyai nilai rata-rata: " + getAverage());

        System.out.println("Status akhir: " + (statusAkhir() ? "Lulus" : "Tidak Lulus"));
        
    }
} 
