public class SearchRekursif {

    static int jumlahPembandingan = 0;

    static int binarySearch(int[] data, int target, int kiri, int kanan) {
        if (kiri > kanan) {
            return -1;
        }

        int tengah = (kiri + kanan) / 2;
        jumlahPembandingan++;

        if (data[tengah] == target) {
            return tengah;
        } else if (target < data[tengah]) {
            return binarySearch(data, target, kiri, tengah - 1);
        } else {
            return binarySearch(data, target, tengah + 1, kanan);
        }
    }

    public static void main(String[] args) {
        int[] data = {12, 25, 33, 37, 48, 57, 86, 92};
        int cari = 48;

        jumlahPembandingan = 0;
        int posisi = binarySearch(data, cari, 0, data.length - 1);

        if (posisi != -1) {
            System.out.println("Data " + cari + " ditemukan di indeks ke-" + posisi);
        } else {
            System.out.println("Data " + cari + " tidak ditemukan.");
        }
        System.out.println("Jumlah pembandingan: " + jumlahPembandingan);
    }
}
