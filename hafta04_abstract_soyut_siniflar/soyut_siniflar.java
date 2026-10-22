package hafta04_abstract_soyut_siniflar;

abstract class Soyut{
    //nesnesi oluşturulamaz yada nesne üzerinde abstract methodlar override edilmelidir.
    //miras verebilir
    //abstract sınıfta en az bir tane abstract method olmalıdır
    abstract void tckimlikAl();
    abstract void ogrenciisimAl();

    void yaz(){
        System.out.println("Somut method içinden yazıldı");
    }
}

class Somut extends Soyut{

    @Override
    void tckimlikAl() {

    }

    @Override
    void ogrenciisimAl() {

    }
}


public class soyut_siniflar {
    public static void main(String[] args) {
        /*Soyut s = new Soyut() {
            @Override
            void tckimlikAl() {

            }

            @Override
            void ogrenciisimAl() {

            }
        };*/  //Yeni sürüm jdk'larda nesne oluşturmaya izin verir fakat
        //abstract methodlar hemen implement edilir.

        Somut som = new Somut();
        som.ogrenciisimAl();
        som.yaz();

    }
}
