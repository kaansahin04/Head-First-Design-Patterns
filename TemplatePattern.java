//KAFEİN HAZIRLAMA UYGULAMASI
public class TemplatePattern {
    public static void main(String[] args){
        CaffeineBeverage tea=new Tea();            //çay hazırlanır; şablon sırası abstract class'ta sabit, farklı adımlar Tea'de tanımlanır
        System.out.println("\n--- Çay hazırlanıyor ---");
        tea.prepareRecipe();

        CaffeineBeverage coffee=new Coffee();      //kahve hazırlanır; aynı abstract class'tan şablon akışı çalışır ama farklı adımlar Coffee'de değişir
        System.out.println("\n--- Kahve hazırlanıyor ---");
        coffee.prepareRecipe();
    }
}

//ORTAK İÇECEK ŞABLONU   ->   Katılımcı Rol: AbstractClass
abstract class CaffeineBeverage{
    //Şablon Metod (Template Method): algoritmanın iskeletini tanımlar; alt sınıfların sırayı bozmaması için final yapılır
    final void prepareRecipe(){
        boilWater();
        brew();
        pourInCup();
        if(customerWantsCondiments()){          //Hook: alt sınıf isterse bu adımı devre dışı bırakabilir veya özelleştirebilir
            addCondiments();
        }
    }

    //alt sınıfların kendi yöntemine göre doldurması zorunlu adımlar
    abstract void brew();
    abstract void addCondiments();

    //tüm içeceklerde aynı olan ortak adımlar
    void boilWater(){ System.out.println("Su kaynatılıyor."); }
    void pourInCup(){ System.out.println("Fincana dolduruluyor."); }

    //Kanca (Hook): varsayılan davranışı olan isteğe bağlı adım; alt sınıflar override edebilir
    boolean customerWantsCondiments(){ return true; }
}

//ÇAY SINIFI   ->   Katılımcı Rol: ConcreteClass
class Tea extends CaffeineBeverage{
    //demleme işi Override edilir
    @Override
    void brew(){ System.out.println("Çay demleniyor / poşet çay bekletiliyor."); }

    @Override
    void addCondiments(){ System.out.println("Limon ekleniyor."); }
}

//KAHVE SINIFI   ->   Katılımcı Rol: ConcreteClass
class Coffee extends CaffeineBeverage{
    //demleme işi Override edilir
    @Override
    void brew(){ System.out.println("Filtreden kahve geçiriliyor."); }

    @Override
    void addCondiments(){ System.out.println("Şeker ve süt ekleniyor."); }

    //isteğe bağlı Hook Override örneği
    @Override
    boolean customerWantsCondiments(){ return false; }
}

//KOPYALA-YAPIŞTIR YÖNTEMİ
//Tea ve Coffee sınıflarında boilWater() ve pourInCup() metodları tekrarlanır; akış sırası değiştiğinde tüm sınıflar tek tek güncellenir.

//*** TEMPLATE METHOD KALIBI ***
//Bir algoritmanın iskeletini bir metodda tanımlar ve bazı adımları alt sınıflara erteler.
//Algoritmanın genel yapısını değiştirmediği sürece, belirli adımların alt sınıflarca yeniden tanımlanmasına olanak tanır.
//HOOK KAVRAMI: abstract class içinde tanımlanan varsayılan (boş veya basit dönüşlü) metoddur. Alt sınıflara bir noktada araya girme veya bir adımı atlama esnekliği verir.

//TASARIM KALIPLARI İLKELERİ
//8. Tasarım İlkesi: Bizi aramayın, biz sizi ararız. (Üstteki (CaffeineBeverage), alttakine (Tea) ne zaman çağırılacağını söyler, o da bağımlılık kurmadan şablona uyar.