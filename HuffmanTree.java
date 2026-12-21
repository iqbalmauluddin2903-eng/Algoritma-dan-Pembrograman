import java.util.PriorityQueue;

class NodeHuffman implements Comparable<NodeHuffman> {
    char huruf;
    int frekuensi;
    NodeHuffman kiri, kanan;

    NodeHuffman(char huruf, int frekuensi) {
        this.huruf = huruf;
        this.frekuensi = frekuensi;
    }

    NodeHuffman(int frekuensi, NodeHuffman kiri, NodeHuffman kanan) {
        this.huruf = '-';
        this.frekuensi = frekuensi;
        this.kiri = kiri;
        this.kanan = kanan;
    }

    @Override
    public int compareTo(NodeHuffman lain) {
        return this.frekuensi - lain.frekuensi;
    }
}

public class HuffmanTree {

    static void cetakKode(NodeHuffman node, String kode) {
        if (node == null)
            return;

        if (node.kiri == null && node.kanan == null) {
            System.out.println("  '" + node.huruf + "' (frek " + node.frekuensi + ") : " + kode);
            return;
        }

        cetakKode(node.kiri, kode + "0");
        cetakKode(node.kanan, kode + "1");
    }

    public static void main(String[] args) {
        char[] huruf = { 'A', 'B', 'C', 'D', 'E' };
        int[] frekuensi = { 5, 9, 12, 13, 16 };

        PriorityQueue<NodeHuffman> antrian = new PriorityQueue<>();
        for (int i = 0; i < huruf.length; i++) {
            antrian.add(new NodeHuffman(huruf[i], frekuensi[i]));
        }

        while (antrian.size() > 1) {
            NodeHuffman kiri = antrian.poll();
            NodeHuffman kanan = antrian.poll();

            NodeHuffman gabungan = new NodeHuffman(kiri.frekuensi + kanan.frekuensi, kiri, kanan);
            antrian.add(gabungan);
        }

        NodeHuffman root = antrian.poll();

        System.out.println("Kode Huffman:");
        cetakKode(root, "");
    }
}
