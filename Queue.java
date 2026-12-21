public class Queue extends Single {

    public boolean apakahKosong() {
        return kepala == null;
    }

    public void masukAntrian(Object dataBaru) {
        tambahAkhir(dataBaru);
    }

    public Object keluarAntrian() {
        if (apakahKosong()) {
            throw new RuntimeException("Antrian kosong!");
        }
        Object dataKeluar = kepala.isiData;
        hapusAwal();                       
        return dataKeluar;
    }

    public Object lihatDepan() {
        if (apakahKosong()) {
            throw new RuntimeException("Antrian kosong!");
        }
        return kepala.isiData;
    }

    public void kosongkan() {
        while (!apakahKosong()) {
            keluarAntrian();
        }
    }

    public static void main(String[] args) {
        Queue antrian = new Queue();

        antrian.masukAntrian(10);
        antrian.masukAntrian(20);
        antrian.masukAntrian(30);
        System.out.print("Isi Antrian  : ");
        antrian.tampilkanSemua();

        System.out.println("Keluar       : " + antrian.keluarAntrian());
        System.out.println("Paling Depan : " + antrian.lihatDepan());

        System.out.print("Sisa Antrian : ");
        antrian.tampilkanSemua();
    }
}