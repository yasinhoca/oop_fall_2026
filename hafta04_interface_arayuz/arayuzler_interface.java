package hafta04_interface_arayuz;

//interface
interface Arayuz{
    // sınıf benzeri tanımlardır
    //sınıflara implement edilerek miras verebilir
    //tüm methodlar miras verilen sınıfta override edilmelidir
    void tckimlikAl();
    void ogrenciismiAl();
    void telnoAl();
}

class Sinif implements Arayuz{

    @Override
    public void tckimlikAl() {

    }

    @Override
    public void ogrenciismiAl() {

    }

    @Override
    public void telnoAl() {

    }
}


public class arayuzler_interface {
    public static void main(String[] args) {
        /*Arayuz a = new Arayuz() {
            @Override
            public void tckimlikAl() {

            }

            @Override
            public void ogrenciismiAl() {

            }

            @Override
            public void telnoAl() {

            }
        }; */ //Arayuz nesnesi oluşturulduğunda içerdeki methodlar IDE  tarafından otomatik olarak implement edilir.

    Sinif s = new Sinif();
    s.ogrenciismiAl();

    }
}
