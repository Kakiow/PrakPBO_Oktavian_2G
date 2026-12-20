|  | Pemrograman Berbasis Objek |
|--|--|
| NIM |  254107020239|
| Nama |  Oktavian Kusuma Alghifari |
| Kelas | TI - 2G |
| Repository | [link] (https://github.com/Kakiow/PrakPBO_Oktavian_2G.git) |

# Labs #10 Abstract Class dan Interface

## Percobaan 1


```
Namaku Ani
Hewan peliharaanku berjalan dengan cara: 
Berjalan dengan KAKI, "tap..tap.."
---------------------------------------------
Namaku Budi
Hewan peliharaanku berjalan dengan cara: 
Berenang dengan SIRIP, "wush..wush.."
---------------------------------------------
```

## Pertanyaan Percobaan 1
1. Jelaskan jalannya program di atas. Mengapa pemanggilan
this.hewanPeliharaan.bergerak() di class Orang menghasilkan output yang berbeda
untuk Ani dan Budi?
Jawab:
Output berbeda karena method bergerak di override oleh setiap subclass dari Hewan dengan implementasi masing-masing
2. Tambahkan baris Hewan hewan = new Hewan(); pada method main(). Tunjukkan hasil
kompilasinya dan jelaskan secara singkat.
Jawab:
Error karena abstract class tidak bisa di buat objek
3. Bolehkah sebuah class yang meng-extend abstract class tidak mengimplementasikan abstract
method induknya? Buktikan dengan menghapus method bergerak() dari class Ikan, lalu
tunjukkan hasil kompilasinya dan jelaskan.
Jawab:
Tidak boleh, setiap subclass dari abstract class wajib melakukan override semua abstract method yang ada di abstract class
4. Tambahkan abstract method public abstract void bernapas(); di dalam class Ikan
tanpa mengubah deklarasi class Ikan. Tunjukkan hasil kompilasinya dan jelaskan aturan yang
dilanggar.
Jawab:
Hasil nya adalah error karena jika sebuah class punya abstract method maka class itu harus di deklarasikan sebagai abstract class

## Percobaan 2

```
Saya REKTOR, memberikan sertifikat cumlaude.
Selamat! silakan perkenalkan diri Anda..
Aku sudah menyelesaikan SKRIPSI
IPK-ku lebih dari 3,51
----------------------------------------
Saya REKTOR, memberikan sertifikat cumlaude.
Selamat! silakan perkenalkan diri Anda..
Aku sudah menyelesaikan TESIS
IPK-ku lebih dari 3,71
----------------------------------------
```

## Pertanyaan Percobaan 2
1. Mengapa pada langkah 7 terjadi error? Tuliskan pesan error-nya dan jelaskan bagaimana
Anda memperbaikinya.
Jawab:
Menghapus pemanggilan method pakRektor.beriSertifikatCumlaude(mhsBiasa);
2. Dapatkah method kuliahDiKampus() dipanggil dari objek sarjanaCumlaude di class
Program? Mengapa demikian?
Jawab:
Bisa karena class Sarjana adalah turunan dari class Mahasiswa
3. Dapatkah method kuliahDiKampus() dipanggil dari parameter mahasiswaCumlaude di
method beriSertifikatCumlaude() pada class Rektor? Mengapa demikian?
Jawab:
Tidak bisa karena parameter dari mahasiswaCumlaude itu adalah interface dan method itu tidak di deklarasikan di interface itu
4. Hapus kata kunci public pada method lulus() di class Sarjana. Tunjukkan hasil
kompilasinya dan jelaskan, lalu kembalikan seperti semula.
Jawab:
Error karena di interface method lulus punya modifier public dan jika di pakai di class sarjana maka modifier nya harus public juga

## Percobaan 3
```
Saya REKTOR, memberikan sertifikat MAWAPRES.
Selamat! Bagaimana Anda bisa berprestasi?
Saya telah menjuarai kompetisi INTERNASIONAL
Saya menerbitkan artikel di jurnal INTERNASIONAL
------------------------------------------------------
```

## Pertanyaan Percobaan 3
1. Pada interface IBerprestasi, ganti modifier public pada method
menjuaraiKompetisi() menjadi protected dan pada method
membuatPublikasiIlmiah() menjadi private. Apa yang terjadi? Jelaskan alasannya
(sertakan capture hasilnya), lalu kembalikan seperti semula.
Jawab:
Method di interface harus punya modifier public jika dirubah menjadi protected dan private maka method tidak bisa digunakan
2. Tambahkan baris IBerprestasi prestasi = new IBerprestasi(); pada method
main(). Mengapa baris tersebut error?
Jawab:
Error karena interface tidak bisa langsung dibuat menjadi objek
3. Apabila Sarjana Berprestasi harus menjuarai kompetisi NASIONAL dan menerbitkan
artikel di jurnal NASIONAL, modifikasilah class-class yang terkait agar di class Program
objek pakRektor dapat memberikan sertifikat mawapres kepada objek sarjanaCumlaude,
dengan output seperti berikut
Jawab:
```
package Jobsheet10;

public class Sarjana extends Mahasiswa implements ICumlaude, IBerprestasi {
    public Sarjana(String nama) {
        super(nama);
    }

    @Override 
    public void lulus() {
        System.out.println("Aku sudah menyelesaikan SKRIPSI");
    }

    @Override 
    public void meraihIPKTinggi() {
        System.out.println("IPK-ku lebih dari 3,51");
    }

    @Override
    public void menjuaraiKompetisi() {
        System.out.println("Saya telah menjuarai kompetisi NASIONAL");
    }

    @Override
    public void membuatPublikasiIlmiah() {
        System.out.println("Saya menerbitkan artikel di jurnal NASIONAL");
    }
}
```

## Tugas 1
```
package Jobsheet10;

public abstract class Binatang {
    protected String nama;
    protected int jmlKaki;

    public Binatang(String nama, int jmlKaki) {
        this.nama = nama;
        this.jmlKaki = jmlKaki;
    }

    public void setNama(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public void setKaki(int jmlKaki) {
        this.jmlKaki = jmlKaki;
    }

    public int getKaki() {
        return jmlKaki;
    }

    public void displayBinatang() {
        System.out.println("Nama: " + getNama());
        System.out.println("Jumlah Kaki: " + getKaki());
    }
}


```
```
package Jobsheet10;

public class Singa extends Binatang implements IKarnivora {
    private String suara;
    private String warnaBulu;

    public Singa(String nama, int jmlKaki, String suara, String warnaBulu) {
        super(nama, jmlKaki);
        this.suara = suara;
        this.warnaBulu = warnaBulu;
    }

    @Override
    public void displayMakan() {
        System.out.println("Jenis: Karnivora");
        System.out.println("Makanan: Daging");
    }

    @Override
    public void displayBinatang() {
        super.displayBinatang();
    }

    public void displayData() {
        displayMakan();
        displayBinatang();
        System.out.println("Suara: " + suara);
        System.out.println("Warna Bulu: " + warnaBulu);
    }
}


```
```
package Jobsheet10;

public class Gorilla extends Binatang implements IKarnivora, IHerbivora {
    private String suara;
    private String warnaBulu;

    public Gorilla(String nama, int jmlKaki, String suara, String warnaBulu) {
        super(nama, jmlKaki);
        this.suara = suara;
        this.warnaBulu = warnaBulu;
    }

    @Override
    public void displayMakan() {
        System.out.println("Jenis: Karnivora + Herbivora");
        System.out.println("Makanan: Daging + Tumbuhan");
    }

    @Override
    public void displayBinatang(){
        super.displayBinatang();
    }

    public void displayData() {
        displayMakan();
        displayBinatang();
        System.out.println("Suara: " + suara);
        System.out.println("Warna Bulu: " + warnaBulu);
    }
}


```
```
package Jobsheet10;

public class Keledai extends Binatang implements IHerbivora {
    private String suara;
    private String warnaBulu;

    public Keledai(String nama, int jmlKaki, String suara, String warnaBulu) {
        super(nama, jmlKaki);
        this.suara = suara;
        this.warnaBulu = warnaBulu;
    }

    @Override
    public void displayMakan() {
        System.out.println("Jenis Herbivora");
        System.out.println("Makanan: Tumbuhan");
    }

    @Override
    public void displayBinatang() {
        super.displayBinatang();
    }

    public void displayData() {
        displayMakan();
        displayBinatang();
        System.out.println("Suara: " + suara);
        System.out.println("Warna Bulu: " + warnaBulu);
    }
}

```
```
package Jobsheet10;

public interface IKarnivora {
    public abstract void displayMakan();
}


```
```

package Jobsheet10;

public interface IHerbivora {
    public abstract void displayMakan();
}

```

```
package Jobsheet10;

public class TugasMain {
    public static void main(String[] args) {
        Keledai keledai = new Keledai("Keledai", 4, "Hehehehe", "Abu-Abu");
        Gorilla gorilla = new Gorilla("Gulali", 4, "Haaum Haaum", "Hitam Manis");
        Singa singa = new Singa("CingaCing", 4, "Roaar Roaaar", "Coklat");
        
        keledai.displayData();
        System.out.println();

        gorilla.displayData();
        System.out.println();

        singa.displayData();
    }
}

```
