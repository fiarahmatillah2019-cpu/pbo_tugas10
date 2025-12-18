package T10_PraktikumPBO; //SOAL 3

class Produk {
    protected String judul;
    protected String penulis;

    public Produk(String judul, String penulis) {
        this.judul = judul;
        this.penulis = penulis;
    }

    // method yang akan dioverride
    public String getInfoProduk() {
        return "Judul: " + judul + ", Penulis: " + penulis;
    }
}

// ===== SUBCLASS KOMIK =====
class Komik extends Produk {
    private int jumlahHalaman;

    public Komik(String judul, String penulis, int jumlahHalaman) {
        super(judul, penulis);
        this.jumlahHalaman = jumlahHalaman;
    }

    // METHOD OVERRIDE
    @Override
    public String getInfoProduk() {
        return "Komik -> Judul: " + judul +
               ", Penulis: " + penulis +
               ", Jumlah Halaman: " + jumlahHalaman;
    }
}

// ===== SUBCLASS GAMES =====
class Games extends Produk {
    private int waktuMain;

    public Games(String judul, String penulis, int waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    // METHOD OVERRIDE
    @Override
    public String getInfoProduk() {
        return "Games -> Judul: " + judul +
               ", Developer: " + penulis +
               ", Waktu Main: " + waktuMain + " jam";
    }
}

public class methodOverride {
    public static void main(String[] args) {

        Produk komik = new Komik("One Piece", "Eiichiro Oda", 950);
        Produk game = new Games("GTA V", "Rockstar Games", 120);

        System.out.println(komik.getInfoProduk());
        System.out.println(game.getInfoProduk());
    }
}
