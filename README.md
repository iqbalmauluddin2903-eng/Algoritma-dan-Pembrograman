<div align="center">

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:ff512f,100:f09819&height=200&section=header&text=ALGODAT%20Java&fontSize=60&fontColor=ffffff&animation=fadeIn&fontAlignY=38&desc=Algoritma%20dan%20Struktur%20Data%20%7C%20Tugas%20Asistensi&descAlignY=60&descSize=18" alt="header"/>

<br/>

<img src="https://readme-typing-svg.demolab.com?font=Fira+Code&weight=600&size=22&pause=1000&color=F09819&center=true&vCenter=true&width=650&lines=Implementasi+Struktur+Data+%26+Algoritma+di+Java;Linked+List%2C+Stack%2C+Queue%2C+Tree%2C+%26+Graph;Sorting%2C+Searching%2C+Huffman%2C+%26+Infix-Postfix" alt="Typing SVG"/>

<br/>

![Java](https://img.shields.io/badge/Java-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)
![Topic](https://img.shields.io/badge/Materi-ALGODAT-blue?style=for-the-badge)
![Files](https://img.shields.io/badge/Program-14%20File%20Java-success?style=for-the-badge)
![License](https://img.shields.io/badge/Tugas-Asistensi-orange?style=for-the-badge)

</div>

---

## 👤 Identitas Mahasiswa

| 📌 Keterangan | 📝 Data |
|:--------------|:--------|
| **Nama** | *Iqbal Mauluddin* |
| **NIM** | *F1D02510011* |
| **Kelas** | *B* |
| **Mata Kuliah** | *Algoritma & Struktur Data (ALGODAT)* |

---

## 📖 Tentang Repository

Folder **Asis** ini berisi kumpulan implementasi struktur data dan algoritma menggunakan bahasa **Java** untuk tugas asistensi mata kuliah **Algoritma & Struktur Data**. Materi yang dicakup mulai dari struktur data linear dasar hingga struktur non-linear dan algoritma pencarian serta pengurutan.

> 🧩 **Cakupan Utama:**
>
> **Linked List** • **Stack** • **Queue** • **Sorting** • **Searching** • **Tree & Huffman** • **Graph**

---

## ✨ Materi & Fitur Utama

- 🔗 **Linked List**: Implementasi *Single*, *Double* (mandiri & *inheritance* dari `Single`), dan *Circular Linked List* lengkap dengan operasi tambah/hapus awal, tengah, dan akhir
- 📚 **Stack (LIFO)**: Implementasi dasar serta aplikasi nyata untuk validasi tanda kurung (`CekKurung`), konversi *Infix–Postfix–Prefix*, dan evaluasi ekspresi matematika
- 🚶 **Queue (FIFO)**: Implementasi antrian berbasis Linked List dengan operasi `masukAntrian`, `keluarAntrian`, dan `lihatDepan`
- 🔃 **Sorting**: 6 algoritma pengurutan (*Bubble, Selection, Insertion, Shell, Quick, Merge*) dalam mode *Ascending* & *Descending* beserta penghitung *compare* dan *exchange*
- 🔍 **Searching**: *Binary Search* secara rekursif dengan pelacakan jumlah pembandingan
- 🌳 **Tree**: *Binary Search Tree* (traversal *Pre-Order, In-Order, Post-Order*, `size`, `height`, `isComplete`) dan *Huffman Tree* menggunakan `PriorityQueue`
- 🕸️ **Graph**: Representasi *Adjacency List* beserta penelusuran **BFS** (*Queue*) dan **DFS** (*Rekursi*)

---

## 🔀 Peta Materi & Arsitektur Kode

Klik bagian di bawah untuk membuka detailnya 👇

<details open>
<summary><b>📊 Peta Struktur Data & Algoritma</b></summary>

<br/>

```mermaid
flowchart TD
    A([🚀 ALGODAT Java]) --> B[Struktur Linear]
    A --> C[Algoritma Dasar]
    A --> D[Struktur Non-Linear]

    B --> B1["Linked List: Single, Double, DoubleExtend, Circular"]
    B --> B2["Stack: Stack, CekKurung, KonversiEkspresi, StackInfixPostfix"]
    B --> B3["Queue: Queue"]

    C --> C1["Sorting: Bubble, Selection, Insertion, Shell, Quick, Merge"]
    C --> C2["Searching: SearchRekursif (Binary Search)"]

    D --> D1["Tree: BinaryTree, HuffmanTree"]
    D --> D2["Graph: GrafSimple (BFS & DFS)"]
```

</details>

<details>
<summary><b>🧱 Hirarki Pewarisan (Inheritance) Antar Class</b></summary>

<br/>

```mermaid
classDiagram
    Single <|-- DoubleExtend : extends
    Single <|-- Stack : extends
    Single <|-- Queue : extends
    Stack <|-- CekKurung : extends

    class Single {
        +KotakData kepala
        +tambahAwal(dataBaru)
        +tambahTengah(patokan, dataBaru)
        +tambahAkhir(dataBaru)
        +hapusAwal()
        +hapusTengah(target)
        +hapusAkhir()
        +tampilkanSemua()
    }
    class DoubleExtend {
        +tampilkanMundur()
    }
    class Stack {
        +tumpuk(dataBaru)
        +ambil()
        +intip()
        +apakahKosong()
        +kosongkan()
    }
    class Queue {
        +masukAntrian(dataBaru)
        +keluarAntrian()
        +lihatDepan()
        +apakahKosong()
        +kosongkan()
    }
    class CekKurung {
        +periksaKurung(ekspresi)
    }
```

</details>

<details>
<summary><b>📚 Daftar Lengkap File & Penjelasan</b></summary>

<br/>

| No | File | Topik | Ringkasan Implementasi |
|:--:|:-----|:------|:-----------------------|
| 1 | `Single.java` | Single Linked List | Node `KotakData` 1 arah (`berikutnya`), operasi tambah/hapus awal, tengah, akhir |
| 2 | `Double.java` | Double Linked List | Node `KotakDataDouble` 2 arah (`berikutnya` & `sebelumnya`), bisa tampil maju & mundur |
| 3 | `DoubleExtend.java` | Double Linked List | Implementasi Double Linked List dengan mewarisi (`extends`) class `Single` |
| 4 | `Circular.java` | Circular Linked List | Node terakhir menunjuk kembali ke `kepala` membentuk rantai melingkar |
| 5 | `Stack.java` | Stack (LIFO) | Mewarisi `Single`; menyediakan `tumpuk`, `ambil`, `intip`, `apakahKosong`, `kosongkan` |
| 6 | `CekKurung.java` | Aplikasi Stack | Mewarisi `Stack`; mengecek keseimbangan tanda kurung `()`, `[]`, `{}` |
| 7 | `KonversiEkspresi.java` | Aplikasi Stack | Konversi `infixToPostfix`, `infixToPrefix`, dan `evaluasiPostfix` memakai `Stack` |
| 8 | `StackInfixPostfix.java` | Aplikasi Stack | Implementasi mandiri `StackSederhana` (array) untuk `infixKePostfix` & `hitungPostfix` |
| 9 | `Queue.java` | Queue (FIFO) | Mewarisi `Single`; menyediakan `masukAntrian`, `keluarAntrian`, `lihatDepan` |
| 10 | `Sorting.java` | Sorting | 6 algoritma (*Bubble, Selection, Insertion, Shell, Quick, Merge*) + hitung *compare* & *exchange* |
| 11 | `SearchRekursif.java` | Searching | *Binary Search* rekursif pada array terurut + hitung `jumlahPembandingan` |
| 12 | `BinaryTree.java` | Binary Tree | `insert`, traversal `preOrder`, `inOrder`, `postOrder`, `size`, `height`, `isComplete` |
| 13 | `HuffmanTree.java` | Huffman Coding | Membangun pohon kompresi memakai `PriorityQueue<NodeHuffman>` & mencetak kode biner |
| 14 | `GrafSimple.java` | Graph | *Undirected graph* dengan *Adjacency List*, penelusuran `bfs` (*Queue*) dan `dfs` (*Rekursi*) |

</details>

---

## 🧪 Contoh Pengujian & Output Program

| Program | Input / Data Uji | Output Utama |
|:--------|:-----------------|:-------------|
| `Sorting` | `{25, 57, 48, 37, 12, 92, 86, 33}` | Terurut *Ascending* `[12, 25, 33, 37, 48, 57, 86, 92]` & *Descending* beserta jumlah *Compare* / *Exchange* |
| `SearchRekursif` | Data `{12, 25, 33, 37, 48, 57, 86, 92}`, cari `48` | Ditemukan di indeks ke-`4` (jumlah pembandingan: `3`) |
| `StackInfixPostfix` | `"6-(2+3)*3"` | Postfix: `6 2 3 + 3 * -` \| Hasil: `-9` |
| `CekKurung` | `"{x+(y-[a+b])}"` vs `"[(])"` | `SEIMBANG` vs `TIDAK SEIMBANG` |
| `BinaryTree` | `{25, 57, 48, 37, 12, 92, 86, 33}` | *In-Order*: `12 25 33 37 48 57 86 92` \| *Size*: `8` \| *Height*: `5` |
| `HuffmanTree` | Huruf `A–E`, frekuensi `{5, 9, 12, 13, 16}` | Kode biner optimal untuk tiap huruf (`0` ke kiri, `1` ke kanan) |
| `GrafSimple` | 6 simpul (`0–5`), mulai dari `0` | BFS: `0 1 2 3 4 5` \| DFS: `0 1 3 4 2 5` |

---

## 🚀 Cara Menjalankan

<details open>
<summary><b>💻 Lewat Terminal / CMD</b></summary>

<br/>

```bash
# 1. Pastikan Java (JDK 8 atau lebih baru) sudah terpasang
java -version

# 2. Compile semua file Java sekaligus (karena ada class yang saling mewarisi)
javac *.java

# 3. Jalankan salah satu program yang diinginkan, misalnya:
java Sorting
java SearchRekursif
java StackInfixPostfix
java GrafSimple
```

</details>

<details>
<summary><b>🧰 Lewat IDE (VS Code / IntelliJ / NetBeans / Eclipse)</b></summary>

<br/>

1. Buka folder `Asis` di IDE Java pilihan kamu
2. Pastikan seluruh file `.java` berada dalam satu folder/package yang sama agar class turunan (`Stack`, `Queue`, `DoubleExtend`, `CekKurung`) dapat mengenali `Single`
3. Buka salah satu file yang memiliki method `main`, lalu klik **Run**

</details>

---

## 📁 Struktur Folder

```text
📦 Asis
 ┣ 📜 BinaryTree.java
 ┣ 📜 CekKurung.java
 ┣ 📜 Circular.java
 ┣ 📜 Double.java
 ┣ 📜 DoubleExtend.java
 ┣ 📜 GrafSimple.java
 ┣ 📜 HuffmanTree.java
 ┣ 📜 KonversiEkspresi.java
 ┣ 📜 Queue.java
 ┣ 📜 SearchRekursif.java
 ┣ 📜 Single.java
 ┣ 📜 Sorting.java
 ┣ 📜 Stack.java
 ┣ 📜 StackInfixPostfix.java
 ┗ 📄 README.md
```

---

<div align="center">

### 🙌 Terima Kasih!

*Dibuat dengan ☕ dan Java oleh* **Iqbal**

<img src="https://capsule-render.vercel.app/api?type=waving&color=0:f09819,100:ff512f&height=120&section=footer" alt="footer"/>

</div>
