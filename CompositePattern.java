//LOKANTA MENÜSÜ UYGULAMASI
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class CompositePattern {
    public static void main(String[] args){
        //alt menüler (Composite) oluşturulur
        MenuComponent pancakeHouseMenu=new Menu2("Kahvaltı Menüsü", "Sabah");
        MenuComponent dinerMenu=new Menu2("Akşam Yemeği Menüsü", "Öğle ve Akşam");
        MenuComponent cafeMenu=new Menu2("Kafe Menüsü", "Tatlı ve İçecek");
        MenuComponent dessertMenu=new Menu2("Tatlı Menüsü", "Özel Tatlılar");

        //kök menü (en dıştaki Composite) oluşturulur
        MenuComponent allMenus=new Menu2("TÜM MENÜLER", "Birleşik Lokanta Menüsü");
        allMenus.add(pancakeHouseMenu);
        allMenus.add(dinerMenu);
        allMenus.add(cafeMenu);

        //yaprak düğümler eklenir
        pancakeHouseMenu.add(new MenuItem2("Krep", 180.0, true));
        dinerMenu.add(new MenuItem2("Köfte", 340.0, false));
        dessertMenu.add(new MenuItem2("Sütlaç", 140.0, true));
        cafeMenu.add(new MenuItem2("Filtre Kahve", 110.0, true));

        //iç içe Composite yapısı (Menu2 içinde Menu2)
        dinerMenu.add(dessertMenu);

        Waitress2 waitress=new Waitress2(allMenus);
        waitress.printMenu();       //tek bir ağaç üzerinden tüm menü yazdırılır
        waitress.printVegetarianMenu();
    }
}

//ORTAK ARAYÜZÜ   ->   Katılımcı Rol: Component
abstract class MenuComponent{
    //Leaf (MenuItem) ve Composite (Menu) sınıflarını tek ortak tipte buluştururken her sınıfa gereksiz metodları zorlamamak için hata fırlatılır
    public void add(MenuComponent menuComponent){ throw new UnsupportedOperationException(); }
    public void remove(MenuComponent menuComponent){ throw new UnsupportedOperationException(); }
    public MenuComponent getChild(int i){ throw new UnsupportedOperationException(); }

    public String getName(){ throw new UnsupportedOperationException(); }
    public String getDescription(){ throw new UnsupportedOperationException(); }
    public double getPrice(){ throw new UnsupportedOperationException(); }
    public boolean isVegetarian(){ throw new UnsupportedOperationException(); }

    public void print(){ throw new UnsupportedOperationException(); }
    public Iterator<MenuComponent> createIterator(){ throw new UnsupportedOperationException(); }
}

//YAPRAK DÜĞÜM   ->   Katılımcı Rol: Leaf
class MenuItem2 extends MenuComponent{
    private final String name;
    private final double price;
    private final boolean vegetarian;

    public MenuItem2(String name, double price, boolean vegetarian){
        this.name=name;
        this.price=price;
        this.vegetarian=vegetarian;
    }

    @Override
    public String getName(){ return name; }

    @Override
    public double getPrice(){ return price; }

    @Override
    public boolean isVegetarian(){ return vegetarian; }

    @Override
    public void print(){
        System.out.print("  "+getName());
        if(isVegetarian()){ System.out.print(" (v)"); }
        System.out.println(", "+getPrice()+" ₺");
    }

    @Override
    public Iterator<MenuComponent> createIterator(){ return new NullIterator(); }
}

//BİRLEŞİK DÜĞÜM (ALT MENÜ / AĞAÇ)   ->   Katılımcı Rol: Composite
class Menu2 extends MenuComponent{
    private final List<MenuComponent> menuComponents=new ArrayList<>();
    private final String name;
    private final String description;

    public Menu2(String name, String description){
        this.name=name;
        this.description=description;
    }

    @Override
    public void add(MenuComponent menuComponent){ menuComponents.add(menuComponent); }

    @Override
    public void remove(MenuComponent menuComponent){ menuComponents.remove(menuComponent); }

    @Override
    public MenuComponent getChild(int i){ return menuComponents.get(i); }

    @Override
    public String getName(){ return name; }

    @Override
    public String getDescription(){ return description; }

    @Override
    public void print(){
        System.out.println("\n"+getName()+", "+getDescription());
        System.out.println("---------------------");

        //içteki her eleman ister Menu2 ister MenuItem2 olsun aynı print() çağrısı çalışır
        for(MenuComponent component : menuComponents){
            component.print();
        }
    }

    @Override
    public Iterator<MenuComponent> createIterator(){
        return new CompositeIterator(menuComponents.iterator());
    }
}

//AĞAÇ GEZGİNİ   ->   Katılımcı Rol: CompositeIterator
class CompositeIterator implements Iterator<MenuComponent>{
    private final List<Iterator<MenuComponent>> stack=new ArrayList<>();

    public CompositeIterator(Iterator<MenuComponent> iterator){
        stack.add(iterator);
    }

    @Override
    public boolean hasNext(){
        if(stack.isEmpty()){ return false; }
        Iterator<MenuComponent> iterator=stack.get(stack.size()-1);
        if(!iterator.hasNext()){
            stack.remove(stack.size()-1);
            return hasNext();
        }
        return true;
    }

    @Override
    public MenuComponent next(){
        if(!hasNext()){ return null; }
        Iterator<MenuComponent> iterator=stack.get(stack.size()-1);
        MenuComponent component=iterator.next();
        stack.add(component.createIterator());
        return component;
    }
}

//BOŞ GEZGİN (YAPRAK DÜĞÜMLER İÇİN)   ->   Katılımcı Rol: NullIterator
class NullIterator implements Iterator<MenuComponent>{
    @Override
    public boolean hasNext(){ return false; }

    @Override
    public MenuComponent next(){ return null; }
}

//İSTEMCİ SINIF   ->   Katılımcı Rol: Client
class Waitress2{
    private final MenuComponent allMenus;

    public Waitress2(MenuComponent allMenus){ this.allMenus=allMenus; }

    public void printMenu(){ allMenus.print(); }

    public void printVegetarianMenu() {
        Iterator<MenuComponent> iterator = allMenus.createIterator();
        System.out.println("\n--- VEJETARYEN MENÜ ---");
        while (iterator.hasNext()) {
            MenuComponent component=iterator.next();
            try{
                if(component.isVegetarian()){ component.print(); }
            }catch(UnsupportedOperationException uoe){
                //Menu2 düğümlerinde isVegetarian() desteklenmediğinden atlanır
            }
        }
    }
}

//AYRI SINIF / AYRI DÖNGÜ YÖNTEMİ
//Menü ve alt menüler farklı tiplerde tutulursa Waitress iç içe ağaç yapısını gezmek için tip kontrolü (instanceof) ve ayrı metodlar yazmak zorunda kalır.

//*** COMPOSITE KALIBI ***
//Nesneler ağaç yapıları hâlinde dizilip parça-bütün hiyerarşileri kurulur. İstemci, tekil nesnelerle (Leaf) ve nesne bileşimleriyle (Composite) aynı şekilde çalışır.