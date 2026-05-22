import java.util.*;

class Pemain {
    int tinggi;
    int berat;

    Pemain(int tinggi, int berat) {
        this.tinggi = tinggi;
        this.berat = berat;
    }
    
    public String toString() {
        return "Tinggi: " + tinggi + " cm, Berat: " + berat + " kg";
    }
}

public class PemainFutsal {
    public static void main(String[] args) {
        ArrayList<Pemain> timA = new ArrayList<>();
        timA.add(new Pemain(168, 50));
        timA.add(new Pemain(170, 60));
        timA.add(new Pemain(165, 56));
        timA.add(new Pemain(168, 55));
        timA.add(new Pemain(172, 60));
        timA.add(new Pemain(170, 70));
        timA.add(new Pemain(169, 66));
        timA.add(new Pemain(165, 56));
        timA.add(new Pemain(171, 72));
        timA.add(new Pemain(166, 56));

        ArrayList<Pemain> timB = new ArrayList<>();
        timB.add(new Pemain(170, 66));
        timB.add(new Pemain(167, 60));
        timB.add(new Pemain(165, 59));
        timB.add(new Pemain(166, 58));
        timB.add(new Pemain(168, 58));
        timB.add(new Pemain(175, 71));
        timB.add(new Pemain(172, 68));
        timB.add(new Pemain(171, 68));
        timB.add(new Pemain(168, 65));
        timB.add(new Pemain(169, 60));

        System.out.println("TIM A");
        for (Pemain p : timA) {
            System.out.println(p);
        }

        System.out.println("\nTIM B");
        for (Pemain p : timB) {
            System.out.println(p);
        }

        Collections.sort(timA, Comparator.comparingInt(p -> p.tinggi));

        System.out.println("\nTIM A SORTING TINGGI ASCENDING");
        for (Pemain p : timA) {
            System.out.println(p);
        }

        Collections.sort(timA, (a, b) -> b.berat - a.berat);

        System.out.println("\nTIM A SORTING BERAT DESCENDING");
        for (Pemain p : timA) {
            System.out.println(p);
        }

        int maxTinggiA = timA.stream().mapToInt(p -> p.tinggi).max().getAsInt();
        int minTinggiA = timA.stream().mapToInt(p -> p.tinggi).min().getAsInt();

        int maxBeratA = timA.stream().mapToInt(p -> p.berat).max().getAsInt();
        int minBeratA = timA.stream().mapToInt(p -> p.berat).min().getAsInt();

        System.out.println("\nDATA MAX & MIN TIM A");
        System.out.println("Tinggi Maksimum : " + maxTinggiA);
        System.out.println("Tinggi Minimum  : " + minTinggiA);
        System.out.println("Berat Maksimum  : " + maxBeratA);
        System.out.println("Berat Minimum   : " + minBeratA);

        ArrayList<Pemain> timC = new ArrayList<>();
        timC.addAll(timB);

        System.out.println("\nDATA TIM C");
        for (Pemain p : timC) {
            System.out.println(p);
        }

        ArrayList<Integer> tinggiB = new ArrayList<>();
        for (Pemain p : timB) {
            tinggiB.add(p.tinggi);
        }

        Collections.sort(tinggiB);

        System.out.println("\nBINARY SEARCH TIM B");
        
        int cari1 = 168;
        int hasil1 = Collections.binarySearch(tinggiB, cari1);

        if (hasil1 >= 0)
            System.out.println("Tinggi " + cari1 + " ditemukan");
        else
            System.out.println("Tinggi " + cari1 + " tidak ditemukan");

        int cari2 = 160;
        int hasil2 = Collections.binarySearch(tinggiB, cari2);

        if (hasil2 >= 0)
            System.out.println("Tinggi " + cari2 + " ditemukan");
        else
            System.out.println("Tinggi " + cari2 + " tidak ditemukan");

        ArrayList<Integer> beratA = new ArrayList<>();

        for (Pemain p : timA) {
            beratA.add(p.berat);
        }

        Collections.sort(beratA);

        System.out.println("\nBINARY SEARCH TIM A");

        int beratCari1 = 56;
        int hasilBerat1 = Collections.binarySearch(beratA, beratCari1);

        if (hasilBerat1 >= 0)
            System.out.println("Berat " + beratCari1 + " ditemukan");
        else
            System.out.println("Berat " + beratCari1 + " tidak ditemukan");

        int beratCari2 = 53;
        int hasilBerat2 = Collections.binarySearch(beratA, beratCari2);

        if (hasilBerat2 >= 0)
            System.out.println("Berat " + beratCari2 + " ditemukan");
        else
            System.out.println("Berat " + beratCari2 + " tidak ditemukan");

        System.out.println("\nDATA YANG SAMA ANTAR TIM");
        for (Pemain a : timA) {
            for (Pemain b : timB) {
                if (a.tinggi == b.tinggi) {
                    System.out.println("Tinggi sama : " + a.tinggi + " cm");
                }
                if (a.berat == b.berat) {
                    System.out.println("Berat sama : " + a.berat + " kg");
                }
            }
        }
    }
}
