package T10_PraktikumPBO; //SOAL 4

class Produk {
    protected String judul;
    protected String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    public String getInfoProduk() {
        return "Judul: " + judul + "| Penulis: " + penulis;
    }
}

class Komik extends Produk {
    private int jumlahHalaman;

    public Komik(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return "Komik: " + judul + "| Penulis: " + penulis +
               "| Halaman: " + jumlahHalaman;
    }
}

public class Protected {
    public static void main(String[] args) {
        Komik k = new Komik("Naruto", "Kishimoto", 500);
        System.out.println(k.getInfoProduk());
    }
}

