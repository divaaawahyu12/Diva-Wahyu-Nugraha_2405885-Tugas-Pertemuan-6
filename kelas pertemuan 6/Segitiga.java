import java.util.Scanner;

public class Segitiga {
    private double alas, tinggi, sisi;
    
    public Segitiga(double alas, double tinggi, double sisi) {
        this.alas = alas;
        this.tinggi = tinggi;
        this.sisi = sisi;
    }
    
    public double getLuas() {
        return (alas * tinggi) / 2;
    }
    
    public double getKeliling() {
        return 3 * sisi;
    }
    
    public void tampilInfo(String nama) {
        System.out.println("\n=== " + nama + " ===");
        System.out.printf("Alas: %.2f, Tinggi: %.2f, Sisi: %.2f\n", alas, tinggi, sisi);
        System.out.printf("Luas: %.2f\nKeliling: %.2f\n", getLuas(), getKeliling());
    }
    
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukkan alas: ");
        double alas = input.nextDouble();
        System.out.print("Masukkan tinggi: ");
        double tinggi = input.nextDouble();
        System.out.print("Masukkan sisi: ");
        double sisi = input.nextDouble();
        
        Segitiga segitiga = new Segitiga(alas, tinggi, sisi);
        segitiga.tampilInfo("HASIL PERHITUNGAN");
        
        input.close();
    }
}
