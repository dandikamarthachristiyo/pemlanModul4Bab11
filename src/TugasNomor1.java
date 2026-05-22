import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

class Pemain {
    String id;
    int tinggi;
    int berat;

    public Pemain(String id, int tinggi, int berat) {
        this.id = id;
        this.tinggi = tinggi;
        this.berat = berat;
    }

    @Override
    public String toString() {
        return id + " (" + tinggi + "cm, " + berat + "kg)";
    }
}

class SortTinggiAsc implements Comparator<Pemain> {
    public int compare(Pemain a, Pemain b) { 
        return a.tinggi - b.tinggi; 
    }
}

class SortTinggiDesc implements Comparator<Pemain> {
    public int compare(Pemain a, Pemain b) { 
        return b.tinggi - a.tinggi; 
    }
}

class SortBeratAsc implements Comparator<Pemain> {
    public int compare(Pemain a, Pemain b) { 
        return a.berat - b.berat; 
    }
}

class SortBeratDesc implements Comparator<Pemain> {
    public int compare(Pemain a, Pemain b) { 
        return b.berat - a.berat; 
    }
}

public class TugasNomor1 {
    public static void main(String[] args) {

        List<Pemain> timA = new ArrayList<>();
        List<Pemain> timB = new ArrayList<>();

        timA.add(new Pemain("A1", 168, 50));
        timA.add(new Pemain("A2", 170, 60));
        timA.add(new Pemain("A3", 165, 56));
        timA.add(new Pemain("A4", 168, 55));
        timA.add(new Pemain("A5", 172, 60));
        timA.add(new Pemain("A6", 170, 70));
        timA.add(new Pemain("A7", 169, 66));
        timA.add(new Pemain("A8", 165, 56));
        timA.add(new Pemain("A9", 171, 72));
        timA.add(new Pemain("A10", 166, 56));

        timB.add(new Pemain("B1", 170, 66));
        timB.add(new Pemain("B2", 167, 60));
        timB.add(new Pemain("B3", 165, 59));
        timB.add(new Pemain("B4", 166, 58));
        timB.add(new Pemain("B5", 168, 58));
        timB.add(new Pemain("B6", 175, 71));
        timB.add(new Pemain("B7", 172, 68));
        timB.add(new Pemain("B8", 171, 68));
        timB.add(new Pemain("B9", 168, 65));
        timB.add(new Pemain("B10", 169, 60));

        System.out.println("=== 1.a SORTING TINGGI BADAN ===");
        
        System.out.println("----- TIM A -----");
        Collections.sort(timA, new SortTinggiAsc());
        System.out.println("Tinggi Ascending (Tim A):");
        cetakPemain(timA);
        Collections.sort(timA, new SortTinggiDesc());
        System.out.println("\nTinggi Descending (Tim A):");
        cetakPemain(timA);
        System.out.println("-----------------");

        System.out.println("\n----- TIM B -----");
        Collections.sort(timB, new SortTinggiAsc());
        System.out.println("Tinggi Ascending (Tim B):");
        cetakPemain(timB);
        Collections.sort(timB, new SortTinggiDesc());
        System.out.println("\nTinggi Descending (Tim B):");
        cetakPemain(timB);
        System.out.println("-----------------");

        System.out.println("\n=== 1.b SORTING BERAT BADAN ===");
        
        System.out.println("----- TIM A -----");
        Collections.sort(timA, new SortBeratAsc());
        System.out.println("Berat Ascending (Tim A):");
        cetakPemain(timA);
        Collections.sort(timA, new SortBeratDesc());
        System.out.println("\nBerat Descending (Tim A):");
        cetakPemain(timA);
        System.out.println("-----------------");

        System.out.println("\n----- TIM B -----");
        Collections.sort(timB, new SortBeratAsc());
        System.out.println("Berat Ascending (Tim B):");
        cetakPemain(timB);
        Collections.sort(timB, new SortBeratDesc());
        System.out.println("\nBerat Descending (Tim B):");
        cetakPemain(timB);
        System.out.println("-----------------");

        System.out.println("\n=== 1.c MAKSIMUM & MINIMUM ===");
        System.out.println("Tim A -> Tinggi Max: " + Collections.max(timA, new SortTinggiAsc()) + " | Min: " + Collections.min(timA, new SortTinggiAsc()));
        System.out.println("Tim A -> Berat Max: " + Collections.max(timA, new SortBeratAsc()) + " | Min: " + Collections.min(timA, new SortBeratAsc()));
        
        System.out.println("Tim B -> Tinggi Max: " + Collections.max(timB, new SortTinggiAsc()) + " | Min: " + Collections.min(timB, new SortTinggiAsc()));
        System.out.println("Tim B -> Berat Max: " + Collections.max(timB, new SortBeratAsc()) + " | Min: " + Collections.min(timB, new SortBeratAsc()));

        System.out.println("\n=== 1.d COPY TIM B KE TIM C ===");
        List<Pemain> timC = new ArrayList<>();
        for (int i = 0; i < timB.size(); i++) {
            timC.add(null);
        }
        Collections.copy(timC, timB);
        System.out.println("Isi Tim C (Hasil Copy dari Tim B): ");
        cetakPemain(timC);
    }

    private static void cetakPemain(List<Pemain> list) {
        for (Pemain p : list) {
            System.out.println(p);
        }
    }
}