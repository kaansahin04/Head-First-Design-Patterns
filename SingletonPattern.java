//ÇİKOLATA KAZANI UYGULAMASI
public class SingletonPattern {
    public static void main(String[] args){
        //istemci, "new" anahtar kelimesi kullanmadan tek örneği getOrnek() üzerinden alır
        ChocolateBoiler kazan1=ChocolateBoiler.getOrnek();
        kazan1.doldur();    //kazan doldurulur (boş değil ve kaynamamış durumda)
        kazan1.kaynat();    //karışım kaynatılır (kaynamış durumda)
        kazan1.boşalt();    //boşaltılır (tekrar boş)

        //2. çağrıda yeni kazan üretilmez; mevcut tek nesne referansı döner
        ChocolateBoiler kazan2=ChocolateBoiler.getOrnek();
        System.out.println("Aynı kazan nesnesi mi? "+(kazan1==kazan2));
    }
}

//TEK ÖRNEK SINIFI   ->   Katılımcı Rol: Singleton
class ChocolateBoiler{
    private boolean boşMu;
    private boolean kaynamışMı;

    //tek örneği tutan static referans
    private static ChocolateBoiler tekOrnek;

    //constructor, private olarak tanımlanarak dışarıdan "new ChocolateBoiler()" ile nesne üretimi engellenir
    private ChocolateBoiler(){     //boş ve kaynamamış olarak üretilir
        boşMu=true;
        kaynamışMı=false;
    }

    //tek nesneye erişim sağlayan global erişim noktası
    public static ChocolateBoiler getOrnek(){
        if(tekOrnek==null){ tekOrnek=new ChocolateBoiler(); }    //ilk ihtiyaç anında tek örnek oluşturulur
        return tekOrnek;
    }

    //kazan doldurma davranışı: yalnızca kazan boşsa çalışır
    public void doldur(){
        if(boşluk()){
            boşMu=false;
            kaynamışMı=false;
            System.out.println("Kazan; süt ve çikolata karışımıyla dolduruluyor.");
        }
    }

    //kaynatma davranışı: kazan dolu ve henüz kaynamamışsa çalışır
    public void kaynat(){
        if(!boşluk()&&!kaynamışlık()){
            kaynamışMı=true;
            System.out.println("Kazandaki karışım kaynatılıyor.");
        }
    }

    //kazan boşaltma davranışı: kazan dolu ve kaynamışsa çalışır
    public void boşalt(){
        if(!boşluk()&&kaynamışlık()){
            boşMu=true;
            kaynamışMı=false;
            System.out.println("Kaynamış süt ve çikolata karışımı kazandan boşaltılıyor.");
        }
    }

    public boolean boşluk(){ return boşMu; }

    public boolean kaynamışlık(){ return kaynamışMı; }
}

//KÜRESEL (GLOBAL) DEĞİŞKEN YAKLAŞIMI
//Tek bir nesneyi global değişken gibi her yerden erişilebilir kılmak, nesne yaşam döngüsünü ve durumunu (örn. dolu/boş) kontrolsüz hâle getirir.

//"public" CONSTRUCTOR KULLANIMI
//Farklı yerlerden "new ChocolateBoiler()" çağrısıyla 1'den fazla kazan nesnesi oluşursa aynı anda iki kazanın yönetilmesi gibi tutarsız durumlara yol açar.

//*** SINGLETON KALIBI ***
//Bir sınıfın yalnızca tek bir örneğinin olması garanti altına alınır ve bu örneğe global bir erişim noktası sağlar.
//Nesne oluşturma işini sınıfın kendi kontrolüne alıp ihtiyaç duyulduğunda tek bir nesnenin paylaşılmasını sağlar.