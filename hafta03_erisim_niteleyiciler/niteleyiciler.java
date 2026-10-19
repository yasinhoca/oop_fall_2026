package hafta03_erisim_niteleyiciler;

class Ogrenci{
    private int ogrenci_no = 90; //kendi sııfında değer atayabiliriz!
    public String ad;
    public String soyad;
    protected String email;
    int tc_kimlik_no;
}

class OgrenciDers extends Ogrenci{
    //miras alınsa bile private değişkenlere burada müdahale edlimez
}


public class niteleyiciler {
    public static void main(String[] args) {
        Ogrenci o = new Ogrenci();
        //o.ogrenci_no = 90;
        o.ad = "Ahmet";
        o.soyad = "Yılmaz";
        o.email = "ay@erbakan.edu.tr";
        o.tc_kimlik_no = 33333330;

        OgrenciDers od = new OgrenciDers();
        //od.ogrenci_no=90; //supercalssta private


    }
}
