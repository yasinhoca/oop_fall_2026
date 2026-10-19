package hafta03_encapsulation;

public class calisan {
    public static void main(String[] args) {
        HastaBilgileri hb = new HastaBilgileri();
        //hb.tc_no= "3333333";
        //hb.hasta_id="4400";
        hb.ad="hasan";
        hb.soyad="yılmaz";

        hb.setTc_no("4444400");
        hb.setHasta_id("5550");
        System.out.println(hb.getTc_no());
        System.out.println(hb.getHasta_id());
    }
}
