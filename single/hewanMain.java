package single;
public class hewanMain {
    public static void main(String[] args) {
        Kucing k = new Kucing();
        k.makan();   // diwarisi dari Hewan
        k.suara();   // milik Kucing
    }
}