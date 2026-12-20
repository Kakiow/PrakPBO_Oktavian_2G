|  | Pemrograman Berbasis Objek |
|--|--|
| NIM |  254107020239|
| Nama |  Oktavian Kusuma Alghifari |
| Kelas | TI - 2G |
| Repository | [link] (https://github.com/Kakiow/PrakPBO_Oktavian_2G.git) |

# Labs #9 Polimorfisme

## Percobaan 1


```
e menunjuk objek PermanentEmployee
e menunjuk objek InternshipEmployee
p menunjuk objek PermanentEmployee
p menunjuk objek ElectricityBill
```

## Pertanyaan Percobaan 1
1. Class apa saja yang merupakan turunan dari class Employee?
Jawab:
Class PermanentEmployee dan class InternshipEmployee
2. Class apa saja yang meng-implements interface Payable?
Jawab:
Class PermanentEmployee dan class ElectricityBill
3. Pada MainPercobaan1, mengapa e dapat diisi dengan objek pEmp (PermanentEmployee) dan
iEmp (InternshipEmployee)?
Jawab:
Karena PermanentEmployee dan InternshipEmployee adalah subclass dari Employee, karena e itu bertipe Employee dan Employee adalah super class dari kedua
subclass itu maka e bisa di isi oleh kedua class itu
4. Pada MainPercobaan1, mengapa p dapat diisi dengan objek pEmp (PermanentEmployee) dan
eBill (ElectricityBill)?
Jawab:
Karena kedua class itu implements ke interface payable
5. Apa penyebab error pada p = iEmp; dan e = eBill;? Bandingkan dengan error pada
Vegetarian v2 = l;.
Jawab:
Karena ada perbedaan tipe data dari ketiga pernyataan itu dimana semua objek yang dituju tidak memiliki hubungan ke super class nya atau ke interface nya
6. Pada GambaranDasar, variabel a bertipe Animal, tetapi getClass() menampilkan Deer. Apa
beda tipe referensi dan tipe objek?
Jawab:
Tipe referensi adalah tipe data yang digunakan untuk deklarasi variabel, tipe objek adalah class asli yang akan dibuat
7. Ambil kesimpulan tentang konsep dan bentuk dasar polimorfisme
Jawab:
Polimorfisme adalah konsep dimana satu referensi bisa dipakai untuk membuat berbagai objek yang punya relasi pewarisan atau melakukan
implements interface

## Percobaan 2

```
Name = Dedik
Registered as permanent employee with salary 500

-------------------
Name = Dedik
Registered as permanent employee with salary 500

---------------
Name = Sunarto
Registered as internship employee for 5 month/s
```

## Pertanyaan Percobaan 2
1. Pada langkah 1, mengapa e.getEmployeeInfo() dan pEmp.getEmployeeInfo()
menghasilkan hasil yang sama?
Jawab:
Karena kedua nya menunjuk objek yang sama, objek yang ditunjuk adalah class PermanentEmployee
2. Mengapa pemanggilan e.getEmployeeInfo() disebut pemanggilan method virtual,
sedangkan pEmp.getEmployeeInfo() tidak?
Jawab:
Karena e bertipe Employee dan menunjuk objek PermanentEmployee, e juga memanggil method lewat referensi superclass
3. Jelaskan maksud virtual method invocation. Mengapa disebut virtual?
Jawab:
Virtual method invocation adalah cara memanggil method hasil dari overriding lewat referensi superclass atau interface
disebut virtual karena method yang dijalankan ditentukan oleh tipe referensi dan tipe objek sebenarnya
4. Pada langkah 3, mengapa pernyataan e.getEmployeeInfo() yang sama menghasilkan
keluaran berbeda?
Jawab:
Karena objek yang ditunjuk variabel e ganti, objek yang ditunjuk e sekarang adalah InternshipEmployee
5. Pada langkah 4, mengapa e.getSalary() ditolak compiler padahal objek yang ditunjuk e
adalah PermanentEmployee?
Jawab:
Karena tipe referensi dari e adalah Employee dan method getSalary() itu punya PermanentEmployee 

## Percobaan 3
```
Name = Dedik
Registered as permanent employee with salary 500

Name = Sunarto
Registered as internship employee for 5 month/s

Total tagihan bulan ini = 1025
```

## Pertanyaan Percobaan 3
1. Mengapa array e dapat berisi objek pEmp (PermanentEmployee) dan iEmp
(InternshipEmployee) yang bertipe berbeda?
Jawab:
Karena e menggunakan tipe referensi Employee dan PermanentEmployee dan InternshipEmployee adalah subclass dari Employee
2. Mengapa array p dapat berisi objek pEmp (PermanentEmployee) dan eBill
(ElectricityBill) yang bertipe berbeda?
Jawab:
Karena p menggunakan tipe referensi Payable dan PermanentEmployee dan Electricitybill implements ke Payable
3. Mengapa terjadi error pada Employee[] e2 = {pEmp, iEmp, eBill};?
Jawab:
Karena ElectricityBill bukan subclass dari Employee
4. Pada perulangan for (Employee emp : e), mengapa setiap elemen menghasilkan teks yang
berbeda padahal pemanggilannya sama? Hubungkan dengan Percobaan 2.
Jawab:
Karena setiap elemen array menunjuk objek yang berbeda
 

## Percobaan 4

```
Total payment = 500
kWH = 5
Category = R-1 (100 per kWH)

-----------------------------------------
Total payment = 525
Name = Dedik
Registered as permanent employee with salary 500

---------------------------------------------
Name = Dedik
Registered as permanent employee with salary 500

You have to pay her/him monthly!!!
-----------------------------------------------
Name = Sunarto
Registered as internship employee for 5 month/s

No need to pay him/her :)
```

## Pertanyaan Percobaan 4
1. Pada MainPercobaan4, mengapa ow.pay(eBill) dan ow.pay(pEmp) dapat dilakukan,
padahal parameter pay() bertipe Payable? Perhatikan bahwa eBill adalah ElectricityBill
dan pEmp adalah PermanentEmployee.
Jawab:
Karena ElectricityBill dan PermanentEmployee melakukan implements interface Payable
2. Apa tujuan membuat parameter bertipe Payable pada method pay() di class Owner?
Jawab:
Supaya method pay() bisa menerima berbagai objek yang melakukan implements ke interface Payable
3. Mengapa ow.pay(iEmp) menyebabkan error?
Jawab:
Karena InternshipEmployee tidak melakukan implements ke interface Payable
4. Pada Owner, untuk apa sintaks p instanceof ElectricityBill diperlukan?
Jawab:
Untuk memeriksa apakah objek yang ditunjuk p adalah objek ElectricityBill


## Tugas 1
```
package Jobsheet6;

public class DaftarGaji {
    private Pegawai[] listPegawai;
    private int jumlah;

    public DaftarGaji(int kapasitas) {
        this.listPegawai = new Pegawai[kapasitas];
        this.jumlah = 0;
    }

    public void addPegawai(Pegawai p) {
       listPegawai[jumlah] = p;
       jumlah++;
    }

    public void printSemuaGaji() {
        for (int i = 0; i < jumlah; i++) {
            System.out.println(listPegawai[i].getNama() + ":" + listPegawai[i].getGaji());
        }
    }
}
```
```
package Jobsheet6;

public class Pegawai {
    protected String nip;
    protected String nama;
    protected String alamat;

    public Pegawai(String nip, String nama, String alamat) {
        this.nip = nip;
        this.nama = nama;
        this.alamat = alamat; 
    }

    public String getNama() {
        return nama;
    }

    public int getGaji() {
        return 1500000;
    }
}
```
```
package Jobsheet6;

public class Dosen extends Pegawai {
    protected int jumlahSKS;
    protected static final int TARIF_SKS = 100000;
    
    public Dosen(String nip, String nama, String alamat) {
        super(nip, nama, alamat);
    }

    public void setSKS(int jumlahSKS) {
        this.jumlahSKS = jumlahSKS;
    }

    @Override 
    public int getGaji() {
        return super.getGaji() + (jumlahSKS * TARIF_SKS);
    }
}
```
```
package Jobsheet6;

public class MainTugas1 {
    public static void main(String[] args) {
        Pegawai pegawai = new Pegawai("01", "Budi", "test");
        Dosen dosen = new Dosen("02", "Siti", "test2");
        dosen.setSKS(12);
        DaftarGaji gaji = new DaftarGaji(10);
        gaji.addPegawai(pegawai);
        gaji.addPegawai(dosen);
        gaji.printSemuaGaji();
    } 
}
```
```
Budi:1500000
Siti:2700000
```

## Tugas 2
```
package Jobsheet6;

public class Televisi {
    public String merek;
    public int jumlahChannel;
    private int channelAktif;

    public Televisi(String merek, int jumlahChannel) {
        this.merek = merek;
        this.jumlahChannel = jumlahChannel;
        this.channelAktif = 1;
    }

    public void pindahChannel(int channel) {
        if (channel >= 1 && channel <= jumlahChannel) {
            this.channelAktif = channel;
        }
    }

    public int getChannelAktif() {
        return channelAktif;
    }
}
```
```
package Jobsheet6;

public class TelevisiModern extends Televisi {
    private String modeTampilan;
    private String dvd;

    public TelevisiModern(String merek, int jumlahChannel) {
        super(merek, jumlahChannel);
        this.dvd = "kosong";
    }

    public void gantiModusTampilan(String mode) {
        this.modeTampilan = mode;
    }

    public void masukkanDVD(String judul) {
        this.dvd = judul;
    }

    public void mainkanDVD() {
        System.out.println("Sedang memainkan DVD: " + dvd);
    }
}
```
```
Channel aktif: 1
Channel aktif sekarang: 20
Sedang memainkan DVD: kosong
Sedang memainkan DVD: The Matrix
```

## Tugas 3
```
package Jobsheet6;

public class Character {
    protected String name;
    protected int level;
    protected int health;

    public Character(String name, int level, int health) {
        this.name = name;
        this.level = level;
        this.health = health;
    }

    public void attack(Character target) {
        target.health -= 10;
    }

    public void showStatus() {
        System.out.println("Name: " + name + "Level: " + level + "Health: " + health);
    }
}
```
```
package Jobsheet6;

public class Angel extends Character {
    protected int potion;

    public Angel(String name, int level, int health, int potion) {
        super(name, level, health);
        this.potion = potion;
    }

    public void cure(Character target) {
        target.health = 100;
        this.potion -= 1;
    }
}
```
```
package Jobsheet6;

public class Human extends Character {
    protected int strength;

    public Human(String name, int level, int health, int strength) {
        super(name, level, health);
        this.strength = strength;
    }

    public void specialAttack(Character target) {
        target.health -= (10 + strength);
    }
}
```
```
package Jobsheet6;

public class Wizard extends Character {
    protected int spell;

    public Wizard(String name, int level, int health, int spell) {
        super(name, level, health);
        this.spell = spell;
    }

    public void magic(Character target) {
        target.health -= 50;
        this.spell -= 1;
    }
}
```
```
Begin game...
Name: EstherLevel: 10Health: 100
Name: JackalLevel: 13Health: 100
Name: QuistisLevel: 20Health: 100
Jackal special attack to quistis, quistis cast magic to jackal,
esther cure jackal, quistis attack esther...
Name: EstherLevel: 10Health: 90
Name: JackalLevel: 13Health: 100
Name: QuistisLevel: 20Health: 83
```

## Tugas 4
1. Jelaskan dengan bahasa Anda sendiri perbedaan hubungan is-a (inheritance) dan has-a
(aggregation/composition), lalu beri satu contoh masing-masing dari jobsheet ini.
Jawab:
Is-a adalah sebuah hubungan dimana ada sebuah class untuk bentuk umum dan ada class untuk bentuk khusus
contoh nya adalah class televisimodern dan class televisi, hubungan has-a adalah sebuah hubungan dimana
sebuah class menjadi atribut dari class lain contoh nya adalah class daftarGaji dan class pegawai
2. Ringkas aturan pewarisan untuk tiga hal berikut dalam 3–5 kalimat: member private,
member protected, dan konstruktor.
Jawab:
Member private hanya bisa di akses dari class nya sendiri, member protected bisa di akses class nya sendiri
dari package yang sama atau subclass nya, konstruktor superclass akan di jalankan dulu daripada konstruktor subclass
