//UZAKTAN KUMANDA / AKILLI EV UYGULAMASI
public class CommandPattern {
    public static void main(String[] args){
        //istemci, somut komutları oluşturur ve alıcıyı komutlara bağlar
        SimpleRemoteControl remote=new SimpleRemoteControl();
        Light livingRoomLight=new Light("Salon");
        GarageDoor garageDoor=new GarageDoor("Garaj");

        //komut nesneleri oluşturulur ve hangi alıcıyı çalıştıracakları tanımlanır
        LightOnCommand livingRoomLightOn=new LightOnCommand(livingRoomLight);
        GarageDoorOpenCommand garageOpen=new GarageDoorOpenCommand(garageDoor);

        //invoker (çağırıcı kumanda), komutun içindeki alıcıyı veya iş detayını bilmeden sadece execute() çağırır
        remote.setCommand(livingRoomLightOn);
        remote.buttonWasPressed();

        remote.setCommand(garageOpen);
        remote.buttonWasPressed();
    }
}

//ORTAK KOMUT ARAYÜZÜ   ->   Katılımcı Rol: Command
interface Command{
    //tüm komutlar için ortak çalıştırma metodu
    void execute();
}

//BOŞ KOMUT (Null Object yaklaşımı)   ->   Katılımcı Rol: ConcreteCommand
//kumandaya henüz gerçek bir komut atanmadığında null kontrolü yapmadan güvenli çalışmayı sağlar
class NoCommand implements Command{
    @Override
    public void execute(){}    //işlem yok
}

//SOMUT KOMUT 1 (IŞIĞI AÇMA İSTEĞİ VE ALICI BİLGİSİ)   ->   Katılımcı Rol: ConcreteCommand
class LightOnCommand implements Command{
    Light light;

    public LightOnCommand(Light light){ this.light=light; }

    @Override
    public void execute(){ light.on(); }    //ışık açılır
}

//SOMUT KOMUT 2 (GARAJ KAPISINI AÇMA İSTEĞİ VE ALICI BİLGİSİ)   ->   Katılımcı Rol: ConcreteCommand
class GarageDoorOpenCommand implements Command{
    GarageDoor garageDoor;

    public GarageDoorOpenCommand(GarageDoor garageDoor){ this.garageDoor=garageDoor; }

    @Override
    public void execute() { garageDoor.up(); }      //garaj kapısı açılır
}

//ALICI SINIF 1   ->   Katılımcı Rol: Receiver
//işi fiilen gerçekleştiren nesne. komutun nasıl yapılacağını bilir
class Light {
    String location;

    public Light(String location){ this.location=location; }

    public void on(){ System.out.println(location+" ışığı açıldı."); }

    public void off(){ System.out.println(location+" ışığı kapatıldı."); }
}

//ALICI SINIF 2   ->   Katılımcı Rol: Receiver
//işi fiilen gerçekleştiren nesne. komutun nasıl yapılacağını bilir
class GarageDoor{
    String location;

    public GarageDoor(String location){ this.location=location; }

    public void up(){ System.out.println(location+" kapısı açıldı."); }

    public void down(){ System.out.println(location+" kapısı kapatıldı."); }
}

//TETİKLEYİCİ SINIF   ->   Katılımcı Rol: Invoker
//komutu tutup tetikleme anı geldiğinde Command arayüzü üzerinden execute() çağırır
class SimpleRemoteControl{
    Command slot;

    public SimpleRemoteControl(){ slot=new NoCommand(); }

    //runtime'da farklı bir komut atanabilir
    public void setCommand(Command command){ slot=command; }

    public void buttonWasPressed(){ slot.execute(); }
}

//DOĞRUDAN ALICI METODU ÇAĞIRMA YAKLAŞIMI
//Kumanda sınıfı doğrudan Light.on(), GarageDoor.up() gibi somut metotları çağırırsa, yeni bir cihaz/işlem eklendiğinde kumanda sınıfı kodunun değiştirilmesi gerekir.

//*** COMMAND KALIBI ***
//Bir istek, parametreler veya farklı işlemlerle birlikte bağımsız bir nesne olarak kapsüllenir.
//Böylece istekleri kuyruğa alma, loglama, geri alma veya tetikleyiciyi alıcıdan ayırma imkânı sağlar.