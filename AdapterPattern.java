//HİNDİ/ÖRDEK ADAPTÖRÜ UYGULAMASI
public class AdapterPattern {
    public static void main(String[] args){
        //istemci, yalnızca Duck arayüzünü tanır ve Duck metodlarını çağırır
        Duck2 mallardDuck2=new MallardDuck2();

        //Adaptee (uyarlanacak nesne)= kendi arayüzüne sahip ama Duck arayüzüne doğrudan uymayan sınıf
        WildHindi wildHindi=new WildHindi();

        //Adapter= WildHindi nesnesini Duck gibi davranacak şekilde sarmalar
        Duck2 hindiAdapter=new HindiAdapter(wildHindi);


        System.out.println("--- Wild Hindi kendi başına ---");
        wildHindi.gobble();
        wildHindi.fly();

        System.out.println("\n--- Yeşilbaş Ördek ---");
        testDuck(mallardDuck2);

        System.out.println("\n--- Hindi Adaptörü (Duck gibi davranıyor) ---");
        testDuck(hindiAdapter);
    }

    //istemci metodu yalnızca hedef arayüzü (Target: Duck) bilir
    static void testDuck(Duck2 duck2){
        duck2.quack();
        duck2.fly();
    }
}

//HEDEF ARAYÜZ   ->   Katılımcı Rol: Target
//istemcinin beklediği ve kullanmak istediği standart arayüz
interface Duck2{
    void quack();
    void fly();
}

//HEDEF ARAYÜZÜ UYGULAYAN SOMUT SINIF
class MallardDuck2 implements Duck2{
    @Override
    public void quack(){ System.out.println("Vak vak!"); }

    @Override
    public void fly(){ System.out.println("Kanatlarımla uçuyorum."); }
}

//UYARLANACAK ARAYÜZ   ->   Katılımcı Rol: Adaptee
//istemcinin beklediği Duck arayüzüyle uyuşmayan sınıf
interface Hindi{
    void gobble();
    void fly();
}

//UYARLANACAK SOMUT SINIF   ->   Katılımcı Rol: Adaptee
class WildHindi implements Hindi{
    @Override
    public void gobble(){ System.out.println("Gulugulu!"); }

    @Override
    public void fly(){ System.out.println("Kısa mesafe uçabiliyorum."); }
}

//ADAPTÖR SINIFI   ->   Katılımcı Rol: Adapter
//Hedef Duck arayüzünü uygular ve içindeki Adaptee (Hindi) nesnesine çağrıları çevirir
class HindiAdapter implements Duck2{
    Hindi hindi;    //istemcinin beklediği davranışı sağlamak için uyarlanacak nesne tutulur

    public HindiAdapter(Hindi hindi){ this.hindi = hindi; }

    //Duck.quack() çağrısı, hindi.gobble() metoduna çevrilir
    @Override
    public void quack(){
        hindi.gobble();
    }

    //Duck.fly() çağrısı, hindi.fly() metoduna çevrilir
    @Override
    public void fly(){
        for (int i = 0; i < 5; i++) { hindi.fly(); }
    }
}

//DOĞRUDAN ARAYÜZ DEĞİŞTİRME YAKLAŞIMI
//Mevcut Hindi veya istemci kodunu doğrudan değiştirmek, eski/mevcut çağrıların bozulmasına
//ve sistemdeki diğer bağımlı sınıfların da etkilenmesine yol açar.

//DECORATOR İLE KARŞILAŞTIRMA NOTU
//Adapter, bir nesnenin arayüzünü başka bir arayüze çevirerek uyumluluk sağlar;
//Decorator ise mevcut arayüzü koruyarak nesneye yeni sorumluluklar/davranışlar ekler.

//*** ADAPTER KALIBI ***
//Bir sınıfın arayüzünü, istemcinin beklediği başka bir arayüze dönüştürür.
//Adapter, uyumsuz arayüzlere sahip sınıfların bir arada çalışmasını sağlar.