package Multiple;

class MotorListrik implements Mesin, Baterai {
    public void start() {
        System.out.println("Motor listrik dinyalakan");
    }
    public void charge() {
        System.out.println("Motor listrik sedang di-charge");
    }
}
