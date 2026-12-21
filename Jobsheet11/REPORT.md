|  | Pemrograman Berbasis Objek |
|--|--|
| NIM |  254107020239|
| Nama |  Oktavian Kusuma Alghifari |
| Kelas | TI - 2G |
| Repository | [link] (https://github.com/Kakiow/PrakPBO_Oktavian_2G.git) |

# Labs #11 SOLID Principle dan Collections

## Percobaan 1


```
Withdrawal failed: A003: insufficient balance for a withdrawal of 70000.0
Withdrawal succeeded, new balance: 70000.0
A001 interest applied, new balance: 505000.0
A001 monthly fee: 0.0
A002 monthly fee: 15000.0
A003 interest applied, new balance: 71400.0
A003 monthly fee: 0.0
```


## Percobaan 2

```
Withdrawal failed: A003: insufficient balance for a withdrawal of 70000.0
Withdrawal succeeded, new balance: 70000.0
A001 interest applied, new balance: 505000.0
A001 monthly fee: 0.0
A002 monthly fee: 15000.0
A003 interest applied, new balance: 71400.0
A003 monthly fee: 0.0
```



## Percobaan 3
```
Withdrawal failed: A003: insufficient balance for a withdrawal of 70000.0
Withdrawal succeeded, new balance: 70000.0
A001 interest applied, new balance: 505000.0
A001 monthly fee: 0.0
A002 monthly fee: 15000.0
A003 interest applied, new balance: 71400.0
A003 monthly fee: 0.0
A003 WITHDRAW 30000.0
A003 DEPOSIT 1400.0
```

## Percobaan 4
```
Withdrawal failed: A003: insufficient balance for a withdrawal of 70000.0
Withdrawal succeeded, new balance: 70000.0
A001 interest applied, new balance: 505000.0
A001 monthly fee: 0.0
A002 monthly fee: 15000.0
A003 interest applied, new balance: 71400.0
A003 monthly fee: 0.0
A003 WITHDRAW 30000.0
A003 DEPOSIT 1400.0
```

## Percobaan 5
```
Withdrawal failed: A003: insufficient balance for a withdrawal of 70000.0
Withdrawal succeeded, new balance: 70000.0
A001 interest applied, new balance: 505000.0
A001 monthly fee: 0.0
A002 monthly fee: 15000.0
A003 interest applied, new balance: 71400.0
A003 monthly fee: 0.0
A003 WITHDRAW 30000.0
A003 DEPOSIT 1400.0
```


## Tugas 1
```
package Jobsheet11;

public class BusinessAccount extends Account {
    private static final double MINIMUM_BALANCE = 1000000;

    public BusinessAccount(String accountNumber, Customer owner, double balance) {
        super(accountNumber, owner, balance);
    }

    @Override
    protected boolean canWithdraw(double amount) {
        return amount > 0 && (getBalance() - amount) >= MINIMUM_BALANCE;
    }

    @Override
    public double monthlyFee() {
        return 0;
    }

    @Override
    public void printInfo() {
        super.printInfo();
        System.out.println("Account type: Business");
    }
}


```
```
Withdrawal failed: A003: insufficient balance for a withdrawal of 70000.0
Withdrawal succeeded, new balance: 70000.0
A001 interest applied, new balance: 505000.0
A001 monthly fee: 0.0
A002 monthly fee: 15000.0
A003 interest applied, new balance: 71400.0
A003 monthly fee: 0.0
A004 monthly fee: 0.0
A001 - Nadia - balance: 505000.0
Account type: Savings, interest rate: 0.01
A002 - Sari - balance: 200000.0
Account type: Checking, overdraft limit: 50000.0
A003 - Rian - balance: 71400.0
Account type: Savings, interest rate: 0.02
A004 - okta - balance: 1.7E7
Account type: Business

```
## Tugas 2
1. sebutkan prinsip SOLID mana yang dibuktikan oleh fakta bahwa Account.java
dan Bank.java tidak berubah sama sekali setelah BusinessAccount ditambahkan,
dan jelaskan mengapa.
Jawab:
Yang dibuktikan adalah open closed principle dan Liskov Substitution principle, OCP dibuktikan dengan cara kita bisa menambah class baru tanpa mengubah
kode yang sudah ada, LSP dibuktikan dengan cara BusinessAccount bisa digunakan sebagai objek Account dan bisa menggunakan method dari Account
2. processMonthEnd() memakai instanceof InterestBearing, bukan instanceof
SavingsAccount. Jelaskan mengapa BusinessAccount otomatis diperlakukan benar
(tidak dikenai bunga) tanpa Bank.java perlu tahu apa pun tentang keberadaannya
Jawab:
Karena BusinessAccount tidak melakukan implements ke interface InterestBearing
3. Suatu saat nanti, InMemoryAccountRepository akan diganti kelas lain yang menyimpan data ke database. Jelaskan mengapa Bank.java tidak perlu diubah satu baris
pun untuk pergantian itu, dan prinsip SOLID mana yang membuat ini mungkin.
Jawab:
Prinsip yang digunakan adalah Dependency Inversion Principle, karena class bank bergantung ke interface
