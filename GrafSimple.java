public class GrafSimple {

    static class NodeTetangga {
        int tujuan;
        NodeTetangga berikutnya;

        NodeTetangga(int tujuan) {
            this.tujuan = tujuan;
            this.berikutnya = null;
        }
    }

    static class AntrianSederhana {
        int[] data;
        int depan = 0;
        int belakang = 0;

        AntrianSederhana(int kapasitas) {
            data = new int[kapasitas];
        }

        void add(int nilai) {
            data[belakang++] = nilai;
        }

        int poll() {
            return data[depan++];
        }

        boolean isEmpty() {
            return depan == belakang;
        }
    }

    int jumlahSimpul;
    NodeTetangga[] tetangga;

    GrafSimple(int jumlahSimpul) {
        this.jumlahSimpul = jumlahSimpul;
        tetangga = new NodeTetangga[jumlahSimpul];
    }

    private void tambahKeDaftar(int asal, int tujuan) {
        NodeTetangga baru = new NodeTetangga(tujuan);
        if (tetangga[asal] == null) {
            tetangga[asal] = baru;
            return;
        }
        NodeTetangga bantu = tetangga[asal];
        while (bantu.berikutnya != null) {
            bantu = bantu.berikutnya;
        }
        bantu.berikutnya = baru;
    }

    void tambahSisi(int a, int b) {
        tambahKeDaftar(a, b);
        tambahKeDaftar(b, a);
    }

    void tampilkanGraf() {
        System.out.println("Adjacency List:");
        for (int i = 0; i < jumlahSimpul; i++) {
            System.out.print("  Simpul " + i + " -> [");
            NodeTetangga bantu = tetangga[i];
            while (bantu != null) {
                System.out.print(bantu.tujuan);
                if (bantu.berikutnya != null) {
                    System.out.print(", ");
                }
                bantu = bantu.berikutnya;
            }
            System.out.println("]");
        }
    }

    void bfs(int mulai) {
        boolean[] sudahDikunjungi = new boolean[jumlahSimpul];
        AntrianSederhana antrian = new AntrianSederhana(jumlahSimpul);

        sudahDikunjungi[mulai] = true;
        antrian.add(mulai);

        System.out.print("BFS dari " + mulai + " : ");
        while (!antrian.isEmpty()) {
            int sekarang = antrian.poll();
            System.out.print(sekarang + " ");

            NodeTetangga bantu = tetangga[sekarang];
            while (bantu != null) {
                int tujuan = bantu.tujuan;
                if (!sudahDikunjungi[tujuan]) {
                    sudahDikunjungi[tujuan] = true;
                    antrian.add(tujuan);
                }
                bantu = bantu.berikutnya;
            }
        }
        System.out.println();
    }

    void dfs(int mulai) {
        boolean[] sudahDikunjungi = new boolean[jumlahSimpul];
        System.out.print("DFS dari " + mulai + " : ");
        dfsRekursif(mulai, sudahDikunjungi);
        System.out.println();
    }

    void dfsRekursif(int sekarang, boolean[] sudahDikunjungi) {
        sudahDikunjungi[sekarang] = true;
        System.out.print(sekarang + " ");

        NodeTetangga bantu = tetangga[sekarang];
        while (bantu != null) {
            int tujuan = bantu.tujuan;
            if (!sudahDikunjungi[tujuan]) {
                dfsRekursif(tujuan, sudahDikunjungi);
            }
            bantu = bantu.berikutnya;
        }
    }

    public static void main(String[] args) {
        GrafSimple graf = new GrafSimple(6);

        graf.tambahSisi(0, 1);
        graf.tambahSisi(0, 2);
        graf.tambahSisi(1, 3);
        graf.tambahSisi(1, 4);
        graf.tambahSisi(2, 5);

        graf.tampilkanGraf();
        graf.bfs(0);
        graf.dfs(0);
    }
}
