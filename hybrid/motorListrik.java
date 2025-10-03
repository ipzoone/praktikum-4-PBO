package hybrid;

class MotorListrik extends Kendaraan implements Mesin, Baterai {
    public void start() {
        System.out.println("Motor listrik dinyalakan");
    }

    public void charge() {
        System.out.println("Motor listrik sedang diisi daya");
    }

    void roda() {
        System.out.println("Motor listrik punya 2 roda");
    }
}
