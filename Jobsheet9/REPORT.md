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
5. Pada Owner, untuk apa casting (ElectricityBill) p diperlukan? Mengapa objek p bertipe
Payable harus di-cast ke eb bertipe ElectricityBill? Petunjuk: method apa yang dikenal
oleh tipe Payable?
Jawab:
Untuk mengubah tipe referensi dari Payable ke ElectricityBill supaya method khusus punya ElectricityBill bisa di akses


## Tugas 1
```
package Jobsheet9;

public interface Destroyable {
    public abstract void destroyed();
}

```
```
package Jobsheet9;

public abstract class Zombie implements Destroyable {
    protected int health;
    protected int level;

    public Zombie(int health, int level) {
        this.health = health;
        this.level = level;
    }

    public abstract void heal();
    public abstract void destroyed();

    public String getZombieInfo() {
        return "Health = " + health + " " + "Level = " + level + " ";
    }
}

```
```
package Jobsheet9;

public class WalkingZombie extends Zombie {
    public WalkingZombie(int health, int level) {
        super(health, level);
    }

    @Override
    public void heal() {
        switch (level) {
            case 1:
                health += health * 10 / 100;
                break;
            case 2:
                health += health * 30 / 100;
                break;
            case 3:
                health += health * 40 / 100;
                break;
        }
        health = Math.min(health, 100);
    }

    @Override
    public void destroyed() {
        health -= health * 20 / 100;
    }

    @Override
    public String getZombieInfo() {
        return "Walking Zombie Data =  " + super.getZombieInfo();
    }
}

```
```
package Jobsheet9;

public class JumpingZombie extends Zombie {
    public JumpingZombie(int health, int level) {
        super(health, level);
    }

    @Override
    public void heal() {
        switch (level) {
            case 1:
                health += health * 30 / 100;
                break;
            case 2:
                health += health * 40 / 100;
                break;
            case 3:
                health += health * 50 / 100;
                break;
        }
        health = Math.min(health, 100);
    }

    @Override
    public void destroyed() {
        health -= health * 10 / 100;
    }

    @Override
    public String getZombieInfo() {
        return "Jumping Zombie Data = " + super.getZombieInfo();
    }
}

```
```
package Jobsheet9;

public class Barrier implements Destroyable {
    private int strength;

    public Barrier(int strength) {
        this.strength = strength;
    }

    public void setStrength(int strength) {
        this.strength = strength;
    }

    public int getStrength(){
        return strength;
    }

    @Override
    public void destroyed() {
        strength = strength * 9 / 10;
    }

    public String getBarrierInfo() {
        return "Barrier strength = " + strength;
    }
}

```
```
package Jobsheet9;

public class Plant {
    public void doDestroy(Destroyable d) {
        d.destroyed();
    }
}

```

```
Walking Zombie Data =  Health = 100 Level = 1 
Jumping Zombie Data = Health = 100 Level = 2 
Barrier strength = 100
----------------------
Walking Zombie Data =  Health = 42 Level = 1 
Jumping Zombie Data = Health = 66 Level = 2 
Barrier strength = 64
```

## Tugas 2
```
package Jobsheet9;

public class MainTugas2 {
    public static void main(String[] args) {
        WalkingZombie wz = new WalkingZombie(100, 1);
        JumpingZombie jz = new JumpingZombie(100, 2);
        Barrier b = new Barrier(100);
        Plant p = new Plant();
        Destroyable[] d = {wz, jz, b};

        for (int i = 0; i < 4; i++) {
            for (Destroyable destroyable : d) {
                p.doDestroy(destroyable);
            }
        }

        for (Destroyable destroyable : d) {
            if (destroyable instanceof Zombie) {
                Zombie z = (Zombie) destroyable;
                z.heal();
                System.out.println(z.getZombieInfo());
            } else if (destroyable instanceof Barrier) {
                Barrier barrier = (Barrier) destroyable;
                System.out.println(barrier.getBarrierInfo());
            }
        }
    }
}

```
```
Walking Zombie Data =  Health = 46 Level = 1 
Jumping Zombie Data = Health = 92 Level = 2 
Barrier strength = 64
```

## Tugas 3
1. Prediksi berhasil karena WalkingZombie adalah subclass dari Zombie
2. Prediksi berhasil karena objek yang ditunjuk z adalah WalkingZombie
3. Prediksi gagal karena tipe referensi dari d adalah destroyable bukan zombie
4. Prediksi berhasil karena dilakukan casting
5. Prediksi gagal karena Zombie adalah abstract class dan tidak bisa dibuat objek
6. Prediksi gagal karena Plant tidak implements ke interface destroyable
7. Prediksi berhasil karena JumpingZombie adalah subclass dari Zombie
8. Prediksi gagal karena objek sebenarnya adalah JumpingZombie bukan WalkingZombie
