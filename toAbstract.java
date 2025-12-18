package T10_PraktikumPBO; //SOAL 6

// ABSTRACT SUPERCLASS
abstract class Produk {
    protected String judul;
    protected String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    // SETTER & GETTER
    public String getJudul() {
        return judul;
    }

    public String getPenulis() {
        return penulis;
    }

    // ABSTRACT METHOD
    public abstract String getInfoProduk();
}

class Komik extends Produk {
    private int jumlahHalaman;

    public Komik(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    @Override
    public String getInfoProduk() {
        return "Komik: " + judul +
               ", Penulis: " + penulis +
               ", Halaman: " + jumlahHalaman;
    }
}

public class toAbstract {
    public static void main(String[] args) {
        Produk p = new Komik("One Piece", "Oda", 1000);
        System.out.println(p.getInfoProduk());
    }
}

