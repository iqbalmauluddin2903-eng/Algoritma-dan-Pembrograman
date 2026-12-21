class KotakDouble extends KotakData {
    KotakDouble sebelumnya;

    KotakDouble(Object dataMasuk) {
        super(dataMasuk);
        sebelumnya = null;
    }
}

public class DoubleExtend extends Single {

    @Override
    void tambahAwal(Object dataBaru) {
        KotakDouble kotakBaru = new KotakDouble(dataBaru);
        if (kepala != null) {
            kotakBaru.berikutnya = kepala;
            ((KotakDouble) kepala).sebelumnya = kotakBaru;
        }
        kepala = kotakBaru;
    }

    @Override
    void tambahAkhir(Object dataBaru) {
        if (kepala == null) {
            tambahAwal(dataBaru);
            return;
        }
        KotakDouble kotakBaru = new KotakDouble(dataBaru);
        posisiSekarang = kepala;
        while (posisiSekarang.berikutnya != null) {
            posisiSekarang = posisiSekarang.berikutnya;
        }
        posisiSekarang.berikutnya = kotakBaru;
        kotakBaru.sebelumnya = (KotakDouble) posisiSekarang;
    }

    @Override
    void hapusAwal() {
        super.hapusAwal();
        if (kepala != null) {
            ((KotakDouble) kepala).sebelumnya = null;
        }
    }

    @Override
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
        ((KotakDouble) posisiSekarang).sebelumnya.berikutnya = null;
    }

    void tampilkanMundur() {
        if (kepala == null) {
            System.out.println("kosong");
            return;
        }
        KotakDouble penunjuk = (KotakDouble) kepala;
        while (penunjuk.berikutnya != null) {
            penunjuk = (KotakDouble) penunjuk.berikutnya;
        }
        while (penunjuk != null) {
            System.out.print(penunjuk.isiData + " <-> ");
            penunjuk = penunjuk.sebelumnya;
        }
        System.out.println("kosong");
    }

    public static void main(String[] args) {
        DoubleExtend list = new DoubleExtend();

        list.tambahAwal("B");
        list.tambahAwal("A");
        list.tambahAkhir("C");
        list.tambahAkhir("D");

        System.out.print("Tampil Maju   : ");
        list.tampilkanSemua();

        System.out.print("Tampil Mundur : ");
        list.tampilkanMundur();

        list.hapusAwal();
        list.hapusAkhir();
        System.out.print("Setelah Hapus : ");
        list.tampilkanSemua();
    }
}
