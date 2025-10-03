import java.util.ArrayList;
import java.util.List;
abstract class Vehicle {
    protected String brand;
    protected String model;
    protected int year;

    public Vehicle(String brand, String model, int year) {
        this.brand = brand;
        this.model = model;
        this.year = year;
    }

    public abstract void startEngine();
    public abstract void stopEngine();

    public void showInfo() {
        System.out.print(year + " " + brand + " " + model);
    }
}

class Car extends Vehicle {
    private int doors;
    private String transmission;

    public Car(String brand, String model, int year, int doors, String transmission) {
        super(brand, model, year);
        this.doors = doors;
        this.transmission = transmission;
    }

    @Override
    public void startEngine() {
        System.out.println("Автомобиль " + brand + " " + model + " завёлся.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Автомобиль " + brand + " " + model + " заглушен.");
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println(" | Дверей: " + doors + " | КПП: " + transmission);
    }
}

class Motorcycle extends Vehicle {
    private String bodyType;
    private boolean hasStorageBox;

    public Motorcycle(String brand, String model, int year, String bodyType, boolean hasStorageBox) {
        super(brand, model, year);
        this.bodyType = bodyType;
        this.hasStorageBox = hasStorageBox;
    }

    @Override
    public void startEngine() {
        System.out.println("Мотоцикл " + brand + " " + model + " завёлся.");
    }

    @Override
    public void stopEngine() {
        System.out.println("Мотоцикл " + brand + " " + model + " заглушен.");
    }

    @Override
    public void showInfo() {
        super.showInfo();
        System.out.println(" | Тип: " + bodyType + " | Бокс: " + (hasStorageBox ? "Есть" : "Нет"));
    }
}

class Garage {
    private String name;
    private List<Vehicle> vehicles = new ArrayList<>();

    public Garage(String name) {
        this.name = name;
    }

    public void parkVehicle(Vehicle v) {
        vehicles.add(v);
        System.out.println("В гараж \"" + name + "\" добавлен транспорт: " + v.brand + " " + v.model);
    }

    public void removeVehicle(Vehicle v) {
        vehicles.remove(v);
        System.out.println("Из гаража \"" + name + "\" удален транспорт: " + v.brand + " " + v.model);
    }

    public List<Vehicle> getVehicles() {
        return vehicles;
    }

    public void showGarageContents() {
        System.out.println("\nСодержимое гаража \"" + name + "\":");
        for (Vehicle v : vehicles) {
            v.showInfo();
        }
    }
}

class Fleet {
    private List<Garage> garages = new ArrayList<>();

    public void addGarage(Garage g) {
        garages.add(g);
        System.out.println("Добавлен новый гараж в автопарк.");
    }

    public void removeGarage(Garage g) {
        garages.remove(g);
        System.out.println("Гараж удален из автопарка.");
    }

    public void searchVehicle(String brand) {
        System.out.println("\nПоиск транспорта по марке \"" + brand + "\":");
        for (Garage g : garages) {
            for (Vehicle v : g.getVehicles()) {
                if (v.brand.equalsIgnoreCase(brand)) {
                    v.showInfo();
                }
            }
        }
    }

    public void showFleet() {
        System.out.println("\nАвтопарк:");
        for (Garage g : garages) {
            g.showGarageContents();
        }
    }
}

 class TransportApp {
    public static void main(String[] args) {
        // Создаем транспорт
        Car car1 = new Car("Toyota", "Camry", 2020, 4, "Автомат");
        Car car2 = new Car("BMW", "X5", 2022, 5, "Механика");
        Motorcycle moto1 = new Motorcycle("Yamaha", "R1", 2019, "Спортбайк", false);
        Motorcycle moto2 = new Motorcycle("Harley-Davidson", "Street 750", 2021, "Круизер", true);

        Garage garageA = new Garage("Гараж A");
        Garage garageB = new Garage("Гараж B");

        garageA.parkVehicle(car1);
        garageA.parkVehicle(moto1);
        garageB.parkVehicle(car2);
        garageB.parkVehicle(moto2);

        Fleet fleet = new Fleet();
        fleet.addGarage(garageA);
        fleet.addGarage(garageB);

        fleet.showFleet();
        fleet.searchVehicle("BMW");


        garageA.removeVehicle(moto1);
        fleet.removeGarage(garageB);

        fleet.showFleet();
    }
}
