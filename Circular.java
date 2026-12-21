class KotakDataCircular {
    Object isiData;
    KotakDataCircular berikutnya;

    KotakDataCircular(Object dataMasuk) {
        isiData = dataMasuk;
        berikutnya = null;
    }
}

public class Circular {
    KotakDataCircular kepala;
    KotakDataCircular posisiSekarang;

    void tambahAwal(Object dataBaru) {
        KotakDataCircular kotakBaru = new KotakDataCircular(dataBaru);

        if (kepala == null) {
            kepala = kotakBaru;
            kotakBaru.berikutnya = kepala;
            return;
        }

        posisiSekarang = kepala;
        while (posisiSekarang.berikutnya != kepala) {
            posisiSekarang = posisiSekarang.berikutnya;
        }

        kotakBaru.berikutnya = kepala;
        posisiSekarang.berikutnya = kotakBaru;
        kepala = kotakBaru;
    }

    void tambahTengah(Object dataPatokan, Object dataBaru) {
        if (kepala == null) {
            System.out.println("Rantai masih kosong.");
            return;
        }

        posisiSekarang = kepala;
        do {
            if (posisiSekarang.isiData.equals(dataPatokan)) {
                KotakDataCircular kotakBaru = new KotakDataCircular(dataBaru);
                kotakBaru.berikutnya = posisiSekarang.berikutnya;
                posisiSekarang.berikutnya = kotakBaru;
                return;
            }
            posisiSekarang = posisiSekarang.berikutnya;
        } while (posisiSekarang != kepala);

        System.out.println("Data " + dataPatokan + " tidak ditemukan.");
    }

    void tambahAkhir(Object dataBaru) {
        KotakDataCircular kotakBaru = new KotakDataCircular(dataBaru);

        if (kepala == null) {
            kepala = kotakBaru;
            kotakBaru.berikutnya = kepala;
            return;
        }

        posisiSekarang = kepala;
        while (posisiSekarang.berikutnya != kepala) {
            posisiSekarang = posisiSekarang.berikutnya;
        }

        posisiSekarang.berikutnya = kotakBaru;
        kotakBaru.berikutnya = kepala;
    }

    void hapusAwal() {
        if (kepala == null) return;

        if (kepala.berikutnya == kepala) {
            kepala = null;
            return;
        }

        posisiSekarang = kepala;
        while (posisiSekarang.berikutnya != kepala) {
            posisiSekarang = posisiSekarang.berikutnya;
        }

        kepala = kepala.berikutnya;
        posisiSekarang.berikutnya = kepala;
    }

    void hapusTengah(Object dataTarget) {
        if (kepala == null) return;

        if (kepala.isiData.equals(dataTarget)) {
            hapusAwal();
            return;
        }

        posisiSekarang = kepala;
        while (posisiSekarang.berikutnya != kepala && !posisiSekarang.berikutnya.isiData.equals(dataTarget)) {
            posisiSekarang = posisiSekarang.berikutnya;
        }

        if (posisiSekarang.berikutnya != kepala) {
            posisiSekarang.berikutnya = posisiSekarang.berikutnya.berikutnya;
        } else {
            System.out.println("Data " + dataTarget + " tidak ditemukan.");
        }
    }

    void hapusAkhir() {
        if (kepala == null) return;

        if (kepala.berikutnya == kepala) {
            kepala = null;
            return;
        }

        posisiSekarang = kepala;
        while (posisiSekarang.berikutnya.berikutnya != kepala) {
            posisiSekarang = posisiSekarang.berikutnya;
        }

        posisiSekarang.berikutnya = kepala;
    }

    void tampilkanSemua() {
        if (kepala == null) {
            System.out.println("kosong");
            return;
        }

        KotakDataCircular penunjukSementara = kepala;
        do {
            System.out.print(penunjukSementara.isiData + " -> ");
            penunjukSementara = penunjukSementara.berikutnya;
        } while (penunjukSementara != kepala);

        System.out.println("(kembali ke " + kepala.isiData + ")");
    }

    public static void main(String[] args) {
        Circular rantai = new Circular();

        rantai.tambahAwal("B");
        rantai.tambahAwal("A");
        rantai.tambahAkhir("D");
        System.out.print("Setelah tambah awal & akhir : ");
        rantai.tampilkanSemua();

        rantai.tambahTengah("B", "C");
        System.out.print("Setelah tambah tengah (C)   : ");
        rantai.tampilkanSemua();

        rantai.hapusTengah("C");
        System.out.print("Setelah hapus tengah (C)    : ");
        rantai.tampilkanSemua();

        rantai.hapusAwal();
        System.out.print("Setelah hapus awal          : ");
        rantai.tampilkanSemua();

        rantai.hapusAkhir();
        System.out.print("Setelah hapus akhir         : ");
        rantai.tampilkanSemua();
    }
}