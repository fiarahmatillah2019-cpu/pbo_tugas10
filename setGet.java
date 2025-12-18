package T10_PraktikumPBO; //SOAL 5

class Produk {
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

    public void setJudul(String judul) {
        this.judul = judul;
    }

    public String getPenulis() {
        return penulis;
    }

    public void setPenulis(String penulis) {
        this.penulis = penulis;
    }

    public String getInfoProduk() {
        return "Judul: " + judul + ", Penulis: " + penulis;
    }
}

class Games extends Produk {
    private int waktuMain;

    public Games(String judul, String penulis, int waktuMain) {
        super(judul, penulis);
        this.waktuMain = waktuMain;
    }

    @Override
    public String getInfoProduk() {
        return "Game: " + getJudul() + ", Developer: " +
               getPenulis() + ", Waktu Main: " + waktuMain + " jam";
    }
}

public class setGet {
    public static void main(String[] args) {
        Games g = new Games("GTA V", "Rockstar", 120);
        System.out.println(g.getInfoProduk());
    }
}

