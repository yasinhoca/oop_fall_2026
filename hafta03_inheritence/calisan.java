package hafta03_inheritence;

public class calisan {
    public static void main(String[] args) {
        Ubf u = new Ubf();
        System.out.println(u.fakulteAd);
        System.out.println(u.fakulteMevcut);

        Muhendislik m = new Muhendislik();
        System.out.println(m.fakulteMevcut);
    }
}
