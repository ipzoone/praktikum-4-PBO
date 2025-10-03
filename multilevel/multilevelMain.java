package multilevel;
import multilevel.Kendaraan;
import multilevel.Mobil;
import multilevel.Sedan;

public class multilevelMain  {
    public static void main(String[] args) {
        Sedan s = new Sedan();
        s.jalan(); // dari Kendaraan
        s.roda();  // dari Mobil
        s.jenis(); // dari Sedan
    }
}
