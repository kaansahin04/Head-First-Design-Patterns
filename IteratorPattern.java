//LOKANTA MENÜSÜ UYGULAMASI
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class IteratorPattern {
    public static void main(String[] args){
        DinerMenu dinerMenu=new DinerMenu();            //dizi tabanlı menü
        CafeMenu cafeMenu=new CafeMenu();               //liste tabanlı menü

        Waitress waitress=new Waitress(dinerMenu, cafeMenu);
        waitress.printMenu();                           //ikisi de aynı Iterator arayüzüyle gezilir
    }
}

//MENÜ KAYNAĞI ARAYÜZÜ   ->   Katılımcı Rol: Aggregate (Menu)
interface Menu{
    Iterator<MenuItem> createIterator();
}

//MENÜ ELEMANI
class MenuItem{
    private final String name;
    private final double price;

    public MenuItem(String name, double price){
        this.name=name;
        this.price=price;
    }

    public String getName(){ return name; }
    public double getPrice(){ return price; }
}

//DİZİ TABANLI MENÜ   ->   Katılımcı Rol: ConcreteAggregate
class DinerMenu implements Menu{
    private static final int MAX_ITEMS=3;
    private int numberOfItems=0;
    private final MenuItem[] menuItems=new MenuItem[MAX_ITEMS];

    public DinerMenu(){
        addItem("Çorba", 120.0);
        addItem("Köfte", 340.0);
        addItem("Sütlaç", 140.0);
    }

    public void addItem(String name, double price){
        if(numberOfItems<MAX_ITEMS){
            menuItems[numberOfItems]=new MenuItem(name, price);
            numberOfItems++;
        }
    }

    @Override
    public Iterator<MenuItem> createIterator(){ return new DinerMenuIterator(menuItems); }
}

//ÖZEL DİZİ GEZGİNİ   ->   Katılımcı Rol: ConcreteIterator
class DinerMenuIterator implements Iterator<MenuItem>{
    private final MenuItem[] items;
    private int position=0;

    public DinerMenuIterator(MenuItem[] items){ this.items=items; }

    @Override
    public boolean hasNext(){ return position<items.length && items[position]!=null; }

    @Override
    public MenuItem next(){
        MenuItem menuItem=items[position];
        position++;
        return menuItem;
    }
}

//LİSTE TABANLI MENÜ   ->   Katılımcı Rol: ConcreteAggregate
class CafeMenu implements Menu{
    private final List<MenuItem> menuItems=new ArrayList<>();

    public CafeMenu(){
        addItem("Filtre Kahve", 110.0);
        addItem("Cheesecake", 190.0);
    }

    public void addItem(String name, double price){ menuItems.add(new MenuItem(name, price)); }

    @Override
    public Iterator<MenuItem> createIterator(){ return menuItems.iterator(); }
}

//İSTEMCİ SINIF   ->   Katılımcı Rol: Client
class Waitress{
    private final Menu dinerMenu;
    private final Menu cafeMenu;

    public Waitress(Menu dinerMenu, Menu cafeMenu){
        this.dinerMenu=dinerMenu;
        this.cafeMenu=cafeMenu;
    }

    public void printMenu(){
        System.out.println("\n--- Akşam Yemeği Menüsü ---");
        printMenu(dinerMenu.createIterator());

        System.out.println("\n--- Kafe Menüsü ---");
        printMenu(cafeMenu.createIterator());
    }

    private void printMenu(Iterator<MenuItem> iterator){
        while(iterator.hasNext()){
            MenuItem item=iterator.next();
            System.out.println(item.getName()+" - "+item.getPrice()+" ₺");
        }
    }
}

//DOĞRUDAN KOLEKSİYON GEZME YÖNTEMİ
//Waitress; DinerMenu için for-döngüsü/indeks, CafeMenu için farklı yapı bilmek zorunda kalır.
//Koleksiyonun iç yapısı (array, List, Map) değiştiğinde istemci kodu da bozulur.

//*** ITERATOR KALIBI ***
//Bir koleksiyonun elemanlarına, altta yatan temsili (dizi, liste, ağaç vb.) açığa çıkarmadan sıralı erişim sağlar.
//Gezinme sorumluluğunu koleksiyonun kendi içinden ayırıp tek tip bir arayüze (Iterator) taşır.

//TASARIM KALIPLARI İLKELERİ
//9. Tasarım İlkesi: Bir sınıfın değişmesi için tek bir nedeni olmalıdır. *Single Responsibility* Koleksiyon veriyi saklamalı; gezinme mantığı ayrı Iterator'da tutulmalıdır.