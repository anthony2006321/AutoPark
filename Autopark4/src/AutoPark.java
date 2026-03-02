// Anthony Farcas, 101339560, COMP 1406B

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.util.ArrayList;
import java.util.List;

public class AutoPark {
    private final int MAX_ITEMS = 10;
    private static int totalItem;
    private String name;
    private double revenue;
    private ObservableList<Item> items;

    public AutoPark(String name) {
        this.name = name;
        revenue = 0;
        items = FXCollections.observableArrayList();
        totalItem = 0;
    }

    public boolean addAnItem(Item item) {
        if (totalItem < MAX_ITEMS) {
            items.add(item);
            totalItem++;
            return true;
        }
        return false;
    }

    public ObservableList<Item> getItems () {
        return items;
    }

    public double getRevenue() {
        return revenue;
    }

    public ObservableList<Item> getMostPopularItems () {
        ObservableList<Item> popular = FXCollections.observableArrayList();

        // Sort items by sold quantity in descending order
        List<Item> sortedItems = new ArrayList<>(items);
        sortedItems.sort((a, b) -> Integer.compare(b.getSoldQuantity(), a.getSoldQuantity()));

        // Add top 3 (or less) to the popular list
        for (int i = 0; i < Math.min(3, sortedItems.size()); i++) {
            popular.add(sortedItems.get(i));
        }

        return popular;
    }

    public static AutoPark createPark() {
        AutoPark park = new AutoPark("VroomVille Vehicle Haven");
        Sedan s1 = new Sedan("Hyundai", "Sonata", "Black", 2020, 35000, 10);
        Sedan s2 = new Sedan("BMW", "3 Series", "White", 2022, 42000, 10);
        park.addAnItem(s1);
        park.addAnItem(s2);
        SUV suv1 = new SUV("Chevy", "Trailblazer", "Red", 2021, true,32000,10);
        SUV suv2 = new SUV("Jeep", "Grand Cherokee", "Green", 2018, false,21000,10);
        park.addAnItem(suv1);
        park.addAnItem(suv2);
        Truck t1 = new Truck("Toyota", "Tacoma", 2019, "goods",true,28000,10);
        Truck t2 = new Truck("Ford", "Ranger", 2022, "equipment",false,30000,10);
        park.addAnItem(t1);
        park.addAnItem(t2);
        MiniVan v1 = new MiniVan("Ford", "Transit", 2020, "goods",true,22000,10);
        MiniVan v2 = new MiniVan("Ram", "ProMaster", 2019, "equipment",false,19000,10);
        park.addAnItem(v1);
        park.addAnItem(v2);
        Tire tire1 = new Tire(10,30,true,390, 20);
        Tire tire2 = new Tire(12,35,false,320,20);
        park.addAnItem(tire1);
        park.addAnItem(tire2);
        return park;
    }
}