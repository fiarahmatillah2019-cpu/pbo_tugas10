package T10_PraktikumPBO; //SOAL 2

// Interface
interface DataUniversitas {
    void tampilData();
}

// Implementasi interface
class UniversitasCianjur implements DataUniversitas {

    @Override
    public void tampilData() {
        System.out.println("Nama Universitas : Universitas Suryakancana");
        System.out.println("Alamat           : Pasir Gede");
        System.out.println("Telepon          : 08123-3210-3123");
        System.out.println("Provinsi         : Java Barat");
        System.out.println("Negara           : Indonesia");
    }
}

// Main class
public class InterfaceDemo {
    public static void main(String[] args) {
        DataUniversitas data = new UniversitasCianjur();
        data.tampilData();
    }
}

