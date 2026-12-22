//EV SİNEMASI UYGULAMASI
public class FacadePattern {
    public static void main(String[] args){
        //alt sistem bileşenleri oluşturulur
        PopcornPopper popper=new PopcornPopper();
        TheaterLights lights=new TheaterLights();
        Screen screen=new Screen();
        Projector projector=new Projector();
        Amplifier amp=new Amplifier();
        StreamingPlayer player=new StreamingPlayer();

        //istemci (client), karmaşık alt sistem yerine tek bir Facade arayüzüyle konuşur
        HomeTheaterFacade homeTheater=new HomeTheaterFacade(popper, lights, screen, projector, amp, player);

        homeTheater.watchMovie("Inception");    //tek çağrıyla tüm açılış adımları sırayla çalıştırılır
        homeTheater.endMovie();                 //tek çağrıyla tüm kapanış adımları sırayla çalıştırılır
    }
}

//BİRLEŞİK VE BASİTLEŞTİRİLMİŞ ARAYÜZ   ->   Katılımcı Rol: Facade
class HomeTheaterFacade{
    private final PopcornPopper popper;
    private final TheaterLights lights;
    private final Screen screen;
    private final Projector projector;
    private final Amplifier amp;
    private final StreamingPlayer player;

    public HomeTheaterFacade(PopcornPopper popper, TheaterLights lights, Screen screen, Projector projector, Amplifier amp, StreamingPlayer player){
        this.popper=popper;
        this.lights=lights;
        this.screen=screen;
        this.projector=projector;
        this.amp=amp;
        this.player=player;
    }

    //istemcinin ihtiyaç duyduğu film izleme metodu
    public void watchMovie(String movie){
        System.out.println("Film izlemeye hazırlanılıyor...");
        popper.on();
        popper.pop();
        lights.dim(10);
        screen.down();
        projector.on();
        projector.wideScreenMode();
        amp.on();
        amp.setStreamingPlayer(player);
        amp.setSurroundSound();
        amp.setVolume(5);
        player.on();
        player.play(movie);
    }

    //istemcinin ihtiyaç duyduğu filmi bitirme metodu
    public void endMovie(){
        System.out.println("\nEv sineması kapatılıyor...");
        popper.off();
        lights.on();
        screen.up();
        projector.off();
        amp.off();
        player.stop();
        player.off();
    }
}

//ALT SİSTEM SINIFLARI   ->   Katılımcı Rol: Subsystem Classes
class PopcornPopper{
    public void on(){ System.out.println("Mısır patlatma makinesi açıldı."); }
    public void off(){ System.out.println("Mısır patlatma makinesi kapatıldı."); }
    public void pop(){ System.out.println("Mısır patlatılıyor..."); }
}

class TheaterLights{
    public void dim(int level){ System.out.println("Işıklar %"+level+" seviyesine kısıldı."); }
    public void on(){ System.out.println("Işıklar açıldı."); }
}

class Screen{
    public void down(){ System.out.println("Perde indirildi."); }
    public void up(){ System.out.println("Perde kaldırıldı."); }
}

class Projector{
    public void on(){ System.out.println("Projektör açıldı."); }
    public void off(){ System.out.println("Projektör kapatıldı."); }
    public void wideScreenMode(){ System.out.println("Geniş ekran modu (16:9) açıldı."); }
}

class Amplifier{
    public void on(){ System.out.println("Amfi açıldı."); }
    public void off(){ System.out.println("Amfi kapatıldı."); }
    public void setStreamingPlayer(StreamingPlayer player){ System.out.println("Amfi girişi oynatıcıya ayarlandı: "+player); }
    public void setSurroundSound(){ System.out.println("Surround ses modu aktif."); }
    public void setVolume(int level){ System.out.println("Ses seviyesi: "+level); }
}

class StreamingPlayer{
    public void on(){ System.out.println("Medya oynatıcı açıldı."); }
    public void off(){ System.out.println("Medya oynatıcı kapatıldı."); }
    public void play(String movie){ System.out.println("Film oynatılıyor: "+movie); }
    public void stop(){ System.out.println("Film durduruldu."); }
}

//DOĞRUDAN KULLANIM YÖNTEMİ
//İstemci; patlatıcı, ışık, perde, projektör, amfi ve oynatıcıyı sırayla açıp kapatmak zorundadır.
//Alt sistemdeki bir adım sırası değiştiğinde veya yeni cihaz eklendiğinde istemci kodu da etkilenir.

//*** FACADE KALIBI ***
//Bir alt sistemdeki arayüz kümesine, birleşik bir arayüz sunar. Karmaşıklığı gizleyip istemciyi alt sistemden ayırır. Alt sistem kullanımını kolaylaştıran arayüz sunar.
//Not: Alt sistem sınıflarını tamamen kilitlemez/kapsüllemez; ileri düzey ihtiyaçta doğrudan erişim yine mümkündür.

//TASARIM KALIPLARI İLKELERİ
//7. Tasarım İlkesi: Yalnızca yakın arkadaşlarınla konuş. (Metodda yalnızca; nesnesine, parametre gelen nesneye, ürettiği nesneye ve bileşenlerine ait metod çağırılmalıdır.