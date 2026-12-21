public class Stack extends Single {

    public boolean apakahKosong() {
        return kepala == null;
    }

    public void tumpuk(Object dataBaru) {
        tambahAwal(dataBaru);
    }

    public Object ambil() {
        if (apakahKosong()) {
            throw new RuntimeException("Stack kosong!");
        }
        Object dataAtas = kepala.isiData; 
        hapusAwal();                   
        return dataAtas;
    }

    public Object intip() {
        if (apakahKosong()) {
            throw new RuntimeException("Stack kosong!");
        }
        return kepala.isiData;
    }

    public void kosongkan() {
        while (!apakahKosong()) {
            ambil();
        }
    }

    public static void main(String[] args) {
        Stack t = new Stack();

        t.tumpuk(10);
        t.tumpuk(20);
        t.tumpuk(30);
        System.out.print("Isi Stack  : ");
        t.tampilkanSemua();

        System.out.println("Ambil      : " + t.ambil());
        System.out.println("Intip      : " + t.intip());

        System.out.print("Sisa Stack : ");
        t.tampilkanSemua();
    }
}