import java.time.Year;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // ==================== Часть 1: Массивы ====================
        System.out.println("=== Часть 1: Годы выпуска 50 случайных машин ===");
        int[] years = new int[50];
        Random random = new Random();
        for (int i = 0; i < years.length; i++) {
            years[i] = 2000 + random.nextInt(26); // от 2000 до 2025
        }

        System.out.println("Машины выпущенные после 2015 года:");
        for (int year : years) {
            if (year > 2015) {
                System.out.print(year + " ");
            }
        }
        System.out.println();

        int currentYear = Year.now().getValue();
        double averageAge = Arrays.stream(years).average().orElse(0);
        averageAge = currentYear - averageAge;
        System.out.printf("Средний возраст авто: %.1f лет%n%n", averageAge);

        // ==================== Часть 2: Коллекции ====================
        System.out.println("=== Часть 2: Работа со списком моделей ===");
        List<String> models = new ArrayList<>(Arrays.asList(
                "Toyota Camry", "BMW X5", "Tesla Model S", "Audi A4",
                "Toyota Camry", "Tesla Model 3", "BMW X5", "Ford Focus",
                "Tesla Model S", "Honda Civic"
        ));
        System.out.println("Исходный список: " + models);


        // Удаление дубликатов и сортировка
        List<String> uniqueModels = models.stream()
                .distinct()
                .sorted(Collections.reverseOrder())
                .collect(Collectors.toList());
        System.out.println("Уникальные модели в обратном порядке: " + uniqueModels);

        // Сохранение в Set
        Set<String> modelSet = new HashSet<>(uniqueModels);
        System.out.println("Сохранено в Set: " + modelSet);

        // Замена Tesla
        for (int i = 0; i < models.size(); i++) {
            if (models.get(i).contains("Tesla")) {
                models.set(i, "ELECTRO_CAR");
            }
        }
        System.out.println("После замены Tesla: " + models);
        System.out.println();

        // ==================== Часть 3: HashSet и сравнение ====================
        System.out.println("=== Часть 3: Сравнение автомобилей ===");
        Set<Car> carSet = new HashSet<>();
        Car car1 = new Car("VIN123", "Camry", "Toyota", 2020, 15000, 25000);
        Car car2 = new Car("VIN456", "X5", "BMW", 2022, 8000, 45000);
        Car car3 = new Car("VIN123", "Corolla", "Toyota", 2019, 30000, 20000); // дубликат VIN
        Car car4 = new Car("VIN789", "Model S", "Tesla", 2023, 5000, 80000);
        Car car5 = new Car("VIN789", "Model 3", "Tesla", 2024, 1000, 60000); // дубликат VIN

        carSet.add(car1);
        carSet.add(car2);
        carSet.add(car3);
        carSet.add(car4);
        carSet.add(car5);

        System.out.println("Размер HashSet: " + carSet.size());
        System.out.println("Элементы HashSet:");
        carSet.forEach(System.out::println);

        // Сортировка по году
        List<Car> carList = new ArrayList<>(carSet);
        Collections.sort(carList);
        System.out.println("\nСортировка по году (от новых к старым):");
        carList.forEach(System.out::println);
        System.out.println();

        // ==================== Часть 4: Stream API ====================
        System.out.println("=== Часть 4: Анализ автопарка ===");
        // Добавим ещё машин
        List<Car> cars = new ArrayList<>(carList);
        cars.add(new Car("VIN999", "Focus", "Ford", 2018, 60000, 15000));
        cars.add(new Car("VIN777", "Civic", "Honda", 2021, 20000, 22000));
        cars.add(new Car("VIN555", "A4", "Audi", 2025, 100, 55000));
        cars.add(new Car("VIN333", "X3", "BMW", 2019, 45000, 30000));
        cars.add(new Car("VIN111", "Camry", "Toyota", 2022, 12000, 28000));

        // 1. Фильтр по пробегу
        List<Car> lowMileageCars = cars.stream()
                .filter(car -> car.getMileage() < 50000)
                .collect(Collectors.toList());
        System.out.println("Машины с пробегом < 50000 км:");
        lowMileageCars.forEach(System.out::println);

        // 2. Топ-3 по цене
        List<Car> top3Expensive = cars.stream()
                .sorted(Comparator.comparingDouble(Car::getPrice).reversed())
                .limit(3)
                .collect(Collectors.toList());
        System.out.println("\nТоп-3 самых дорогих машин:");
        top3Expensive.forEach(System.out::println);

        // 3. Средний пробег
        double averageMileage = cars.stream()
                .mapToInt(Car::getMileage)
                .average()
                .orElse(0);
        System.out.printf("\nСредний пробег всех машин: %.1f км%n", averageMileage);

        // 4. Группировка по производителю
        Map<String, List<Car>> carsByManufacturer = cars.stream()
                .collect(Collectors.groupingBy(Car::getManufacturer));
        System.out.println("\nГруппировка по производителю:");
        carsByManufacturer.forEach((manu, list) ->
                System.out.println(manu + ": " + list.size() + " машин(ы)"));
    }
}
