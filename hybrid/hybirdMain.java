package hybrid;

public class hybirdMain {
    public static void main(String[] args) {
        // Mobil (hierarchical)
        Mobil mbl = new Mobil();
        mbl.jalan();
        mbl.roda();

        System.out.println("----------------");

        // Motor Listrik (hierarchical + multiple via interface)
        MotorListrik ml = new MotorListrik();
        ml.jalan();   // dari Kendaraan
        ml.roda();    // khusus MotorListrik
        ml.start();   // dari Mesin
        ml.charge();  // dari Baterai
    }
}
