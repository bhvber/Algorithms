import java.util.*;

class City {
    private String name;
    private int arrivalTime;

    public City(String name, int arrivalTime) {
        this.name = name;
        this.arrivalTime = arrivalTime;
    }

    public String getName() {
        return name;
    }

    public int getArrivalTime() {
        return arrivalTime;
    }

    public void setArrivalTime(int arrivalTime) {
        this.arrivalTime = arrivalTime;
    }

    @Override
    public String toString() {
        return name + " (прибытие: " + arrivalTime + " мин)";
    }
}

class BusRoute {
    private LinkedList<City> route;
    private String routeName;

    public BusRoute(String routeName) {
        this.routeName = routeName;
        this.route = new LinkedList<>();
    }

    public void addStart(String cityName, int time) {
        route.addFirst(new City(cityName, time));
        updateTimes();
    }

    public void addEnd(String cityName, int time) {
        route.addLast(new City(cityName, time));
    }

    public void insertAfter(String cityName, String newCityName, int additionalTime) {
        for (int i = 0; i < route.size(); i++) {
            if (route.get(i).getName().equals(cityName)) {
                int newTime = route.get(i).getArrivalTime() + additionalTime;
                route.add(i + 1, new City(newCityName, newTime));
                updateTimesFrom(i + 2);
                return;
            }
        }
        System.out.println("Город " + cityName + " не найден в маршруте");
    }

    private void updateTimesFrom(int startIndex) {
        for (int i = startIndex; i < route.size(); i++) {
            City prev = route.get(i - 1);
            City curr = route.get(i);
            int diff = curr.getArrivalTime() - prev.getArrivalTime();
            if (diff <= 0) {
                curr.setArrivalTime(prev.getArrivalTime() + 30); // добавляем 30 минут по умолчанию
            }
        }
    }

    private void updateTimes() {
        // Обновляем времена прибытия, чтобы они были последовательными
        for (int i = 1; i < route.size(); i++) {
            City prev = route.get(i - 1);
            City curr = route.get(i);
            if (curr.getArrivalTime() <= prev.getArrivalTime()) {
                curr.setArrivalTime(prev.getArrivalTime() + 30);
            }
        }
    }

    public int getTotalTime() {
        if (route.isEmpty()) return 0;
        return route.getLast().getArrivalTime() - route.getFirst().getArrivalTime();
    }

    public void display() {
        System.out.println("\n=== Маршрут: " + routeName + " ===");
        System.out.println("Общее время: " + getTotalTime() + " минут");
        System.out.println("Остановки:");
        for (int i = 0; i < route.size(); i++) {
            System.out.println((i + 1) + ". " + route.get(i));
        }
        System.out.println("========================\n");
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        BusRoute route = new BusRoute("Маршрут №5");

        // Начальные данные
        route.addStart("Москва", 0);
        route.addEnd("Сергиев Посад", 90);
        route.addEnd("Переславль-Залесский", 150);
        route.addEnd("Ростов Великий", 200);
        route.addEnd("Ярославль", 280);

        System.out.println("Программа управления автобусным маршрутом");

        while (true) {
            System.out.println("\nМеню:");
            System.out.println("1. Показать маршрут");
            System.out.println("2. Добавить остановку в начало");
            System.out.println("3. Добавить остановку в конец");
            System.out.println("4. Вставить остановку после существующей");
            System.out.println("5. Общее время маршрута");
            System.out.println("6. Выход");
            System.out.print("Выберите действие: ");

            int choice;
            try {
                choice = Integer.parseInt(scanner.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Введите число!");
                continue;
            }

            switch (choice) {
                case 1:
                    route.display();
                    break;
                case 2:
                    System.out.print("Название города: ");
                    String startCity = scanner.nextLine();
                    System.out.print("Время прибытия (минут от начала): ");
                    int startTime = Integer.parseInt(scanner.nextLine());
                    route.addStart(startCity, startTime);
                    System.out.println("Остановка добавлена в начало");
                    break;
                case 3:
                    System.out.print("Название города: ");
                    String endCity = scanner.nextLine();
                    System.out.print("Время прибытия (минут от начала): ");
                    int endTime = Integer.parseInt(scanner.nextLine());
                    route.addEnd(endCity, endTime);
                    System.out.println("Остановка добавлена в конец");
                    break;
                case 4:
                    System.out.print("После какого города вставить: ");
                    String afterCity = scanner.nextLine();
                    System.out.print("Название нового города: ");
                    String newCity = scanner.nextLine();
                    System.out.print("Дополнительное время (минут): ");
                    int addTime = Integer.parseInt(scanner.nextLine());
                    route.insertAfter(afterCity, newCity, addTime);
                    System.out.println("Остановка добавлена после " + afterCity);
                    break;
                case 5:
                    System.out.println("Общее время маршрута: " + route.getTotalTime() + " минут");
                    break;
                case 6:
                    System.out.println("Программа завершена.");
                    scanner.close();
                    return;
                default:
                    System.out.println("Неверный выбор. Попробуйте снова.");
            }
        }
    }
}