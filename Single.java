class KotakData {
    Object isiData;    
    KotakData berikutnya;  

    KotakData(Object dataMasuk) {
        isiData = dataMasuk;
        berikutnya = null;
    }
}

public class Single {
    KotakData kepala;        
    KotakData posisiSekarang; 

    void tambahAwal(Object dataBaru) {
        KotakData kotakBaru = new KotakData(dataBaru);
        kotakBaru.berikutnya = kepala;
        kepala = kotakBaru;           
    }

    void tambahTengah(Object dataPatokan, Object dataBaru) {
        posisiSekarang = kepala;

        while (posisiSekarang != null && !posisiSekarang.isiData.equals(dataPatokan)) {
            posisiSekarang = posisiSekarang.berikutnya;
        }

        if (posisiSekarang != null) {
            KotakData kotakBaru = new KotakData(dataBaru);
            kotakBaru.berikutnya = posisiSekarang.berikutnya;
            posisiSekarang.berikutnya = kotakBaru;
        } else {
            System.out.println("Data " + dataPatokan + " tidak ditemukan.");
        }
    }

    void tambahAkhir(Object dataBaru) {
        KotakData kotakBaru = new KotakData(dataBaru);

        if (kepala == null) {
            kepala = kotakBaru;
            return;
        }

        posisiSekarang = kepala;
        while (posisiSekarang.berikutnya != null) {
            posisiSekarang = posisiSekarang.berikutnya;
        }
        posisiSekarang.berikutnya = kotakBaru;
    }

    void hapusAwal() {
        if (kepala != null) {
            kepala = kepala.berikutnya; 
        }
    }

    void hapusTengah(Object dataTarget) {
        if (kepala == null) return;

        if (kepala.isiData.equals(dataTarget)) {
            hapusAwal();
            return;
        }

        posisiSekarang = kepala;
        while (posisiSekarang.berikutnya != null && !posisiSekarang.berikutnya.isiData.equals(dataTarget)) {
            posisiSekarang = posisiSekarang.berikutnya;
        }

        if (posisiSekarang.berikutnya != null) {
            posisiSekarang.berikutnya = posisiSekarang.berikutnya.berikutnya;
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
        while (posisiSekarang.berikutnya.berikutnya != null) {
            posisiSekarang = posisiSekarang.berikutnya;
        }
        posisiSekarang.berikutnya = null; 
    }

    void tampilkanSemua() {
        KotakData penunjukSementara = kepala; 
        while (penunjukSementara != null) {
            System.out.print(penunjukSementara.isiData + " -> ");
            penunjukSementara = penunjukSementara.berikutnya;
        }
        System.out.println("kosong");
    }

    public static void main(String[] args) {
        Single rantai = new Single();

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