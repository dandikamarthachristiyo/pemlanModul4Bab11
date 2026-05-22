import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TugasNomor2 {
    public static void main(String[] args) {
        
        System.out.println("=== 2.a IMPLEMENTASI ARRAYLIST ===");
        ArrayList<Integer> tinggiTimA = new ArrayList<>();
        tinggiTimA.add(168); 
        tinggiTimA.add(170); 
        tinggiTimA.add(165);
        tinggiTimA.add(168); 
        tinggiTimA.add(172); 
        tinggiTimA.add(170);
        tinggiTimA.add(169); 
        tinggiTimA.add(165); 
        tinggiTimA.add(171);
        tinggiTimA.add(166);

        ArrayList<Integer> beratTimA = new ArrayList<>();
        beratTimA.add(50); 
        beratTimA.add(60); 
        beratTimA.add(56);
        beratTimA.add(55); 
        beratTimA.add(60); 
        beratTimA.add(70);
        beratTimA.add(66); 
        beratTimA.add(56); 
        beratTimA.add(72);
        beratTimA.add(56);
        
        ArrayList<Integer> tinggiTimB = new ArrayList<>();
        tinggiTimB.add(170); 
        tinggiTimB.add(167); 
        tinggiTimB.add(165);
        tinggiTimB.add(166); 
        tinggiTimB.add(168); 
        tinggiTimB.add(175);
        tinggiTimB.add(172); 
        tinggiTimB.add(171); 
        tinggiTimB.add(168);
        tinggiTimB.add(169);

        ArrayList<Integer> beratTimB = new ArrayList<>();
        beratTimB.add(66); 
        beratTimB.add(60); 
        beratTimB.add(59);
        beratTimB.add(58); 
        beratTimB.add(58); 
        beratTimB.add(71);
        beratTimB.add(68); 
        beratTimB.add(68); 
        beratTimB.add(65);
        beratTimB.add(60);
        
        System.out.println("Data berhasil dimasukkan ke ArrayList masing-masing.");

        Collections.sort(tinggiTimB);
        Collections.sort(beratTimA);

        System.out.println("\n=== 2.b PENCARIAN TINGGI DI TIM B ===");
        cariDanHitung(tinggiTimB, 168, "Tinggi");
        cariDanHitung(tinggiTimB, 160, "Tinggi");

        System.out.println("\n=== 2.c PENCARIAN BERAT DI TIM A ===");
        cariDanHitung(beratTimA, 56, "Berat");
        cariDanHitung(beratTimA, 53, "Berat");

        System.out.println("\n=== 2.d CEK KESAMAAN TIM A DAN TIM B ===");
        boolean cekTinggi = Collections.disjoint(tinggiTimA, tinggiTimB);
        boolean cekBerat = Collections.disjoint(beratTimA, beratTimB);
        
        System.out.println("Ada pemain dengan Tinggi Badan sama? : " + (!cekTinggi ? "Ya, ada" : "Tidak ada"));
        System.out.println("Ada pemain dengan Berat Badan sama?  : " + (!cekBerat ? "Ya, ada" : "Tidak ada"));
    }

    private static void cariDanHitung(List<Integer> list, int key, String jenis) {
        int index = Collections.binarySearch(list, key);
        
        if (index >= 0) {
            int jumlah = Collections.frequency(list, key);
            System.out.println(jenis + " " + key + " ditemukan! Jumlah: " + jumlah + " orang.");
        } else {
            System.out.println(jenis + " " + key + " TIDAK ditemukan.");
        }
    }
}