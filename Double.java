class KotakDataDouble {
    Object isiData;
    KotakDataDouble berikutnya;
    KotakDataDouble sebelumnya;

    KotakDataDouble(Object dataMasuk) {
        isiData = dataMasuk;
        berikutnya = null;
        sebelumnya = null;
    }
}

public class Double {
    KotakDataDouble kepala;
    KotakDataDouble posisiSekarang;

    void tambahAwal(Object dataBaru) {
        KotakDataDouble kotakBaru = new KotakDataDouble(dataBaru);
        if (kepala != null) {
            kotakBaru.berikutnya = kepala;
            kepala.sebelumnya = kotakBaru;
        }
        kepala = kotakBaru;
    }

    void tambahTengah(Object dataPatokan, Object dataBaru) {
        posisiSekarang = kepala;

        while (posisiSekarang != null && !posisiSekarang.isiData.equals(dataPatokan)) {
            posisiSekarang = posisiSekarang.berikutnya;
        }

        if (posisiSekarang != null) {
            KotakDataDouble kotakBaru = new KotakDataDouble(dataBaru);
            kotakBaru.berikutnya = posisiSekarang.berikutnya;
            kotakBaru.sebelumnya = posisiSekarang;

            if (posisiSekarang.berikutnya != null) {
                posisiSekarang.berikutnya.sebelumnya = kotakBaru;
            }
            posisiSekarang.berikutnya = kotakBaru;
        } else {
            System.out.println("Data " + dataPatokan + " tidak ditemukan.");
        }
    }

    void tambahAkhir(Object dataBaru) {
        KotakDataDouble kotakBaru = new KotakDataDouble(dataBaru);

        if (kepala == null) {
            kepala = kotakBaru;
            return;
        }

        posisiSekarang = kepala;
        while (posisiSekarang.berikutnya != null) {
            posisiSekarang = posisiSekarang.berikutnya;
        }
        posisiSekarang.berikutnya = kotakBaru;
        kotakBaru.sebelumnya = posisiSekarang;
    }

    void hapusAwal() {
        if (kepala != null) {
            kepala = kepala.berikutnya;
            if (kepala != null) {
                kepala.sebelumnya = null;
            }
        }
    }

    void hapusTengah(Object dataTarget) {
        if (kepala == null) return;

        if (kepala.isiData.equals(dataTarget)) {
            hapusAwal();
            return;
        }

        posisiSekarang = kepala;
        while (posisiSekarang != null && !posisiSekarang.isiData.equals(dataTarget)) {
            posisiSekarang = posisiSekarang.berikutnya;
        }

        if (posisiSekarang != null) {
            if (posisiSekarang.berikutnya != null) {
                posisiSekarang.berikutnya.sebelumnya = posisiSekarang.sebelumnya;
            }
            posisiSekarang.sebelumnya.berikutnya = posisiSekarang.berikutnya;
        } else {
            System.out.println("Data " + dataTarget + " tidak ditemukan.");
        }
    }

    void hapusAkhir() {
        if (kepala == null) return;

        if (kepala.berikutnya == null) {
            kepala = null;
            return;
        }

        posisiSekarang = kepala;
        while (posisiSekarang.berikutnya != null) {
            posisiSekarang = posisiSekarang.berikutnya;
        }
        posisiSekarang.sebelumnya.berikutnya = null;
    }

    void tampilkanSemua() {
        KotakDataDouble penunjukSementara = kepala;
        while (penunjukSementara != null) {
            System.out.print(penunjukSementara.isiData + " <-> ");
            penunjukSementara = penunjukSementara.berikutnya;
        }
        System.out.println("kosong");
    }
    void tampilkanMundur() {
        if (kepala == null) {
            System.out.println("kosong");
            return;
        }

        KotakDataDouble penunjukSementara = kepala;
        while (penunjukSementara.berikutnya != null) {
            penunjukSementara = penunjukSementara.berikutnya;
        }

        while (penunjukSementara != null) {
            System.out.print(penunjukSementara.isiData + " <-> ");
            penunjukSementara = penunjukSementara.sebelumnya;
        }
        System.out.println("kosong");
    }

    public static void main(String[] args) {
        Double rantai = new Double();

        rantai.tambahAwal("B");
        rantai.tambahAwal("A");
        rantai.tambahAkhir("D");
        System.out.print("Setelah tambah awal & akhir : ");
        rantai.tampilkanSemua();

        rantai.tambahTengah("B", "C");
        System.out.print("Setelah tambah tengah (C)   : ");
        rantai.tampilkanSemua();

        System.out.print("Tampilkan mundur            : ");
        rantai.tampilkanMundur();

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