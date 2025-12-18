package T10_PraktikumPBO; //SOAL 1

// Kelas induk
class Bentuk {
    public double luas() {
        return 0;
    }
}

// Kelas Persegi Panjang
class PersegiPanjang extends Bentuk {
    double panjang = 10;
    double lebar = 5;

    @Override
    public double luas() {
        return panjang * lebar;
    }
}

// Kelas Bujur Sangkar
class BujurSangkar extends Bentuk {
    double sisi = 6;

    @Override
    public double luas() {
        return sisi * sisi;
    }
}

// Kelas Segitiga
class Segitiga extends Bentuk {
    double alas = 8;
    double tinggi = 4;

    @Override
    public double luas() {
        return 0.5 * alas * tinggi;
    }
}

// Kelas Lingkaran
class Lingkaran extends Bentuk {
    double r = 7;

    @Override
    public double luas() {
        return 3.14 * r * r;
    }
}

// Main class
public class PolimorfismeDemo {
    public static void main(String[] args) {
        Bentuk b1 = new PersegiPanjang();
        Bentuk b2 = new BujurSangkar();
        Bentuk b3 = new Segitiga();
        Bentuk b4 = new Lingkaran();

        System.out.println("Luas Persegi Panjang : " + b1.luas());
        System.out.println("Luas Bujur Sangkar   : " + b2.luas());
        System.out.println("Luas Segitiga        : " + b3.luas());
        System.out.println("Luas Lingkaran       : " + b4.luas());
    }
}

