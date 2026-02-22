import java.util.*;
class Customer {
    private int id;
    private int items;

    public Customer(int id) {
        this.id = id;
        this.items = new Random().nextInt(10) + 1; // 1-10 товаров
    }

    public int getId() {
        return id;
    }

    public int getItems() {
        return items;
    }

    public void serve() {
        if (items > 0) {
            items--;
        }
    }

    public boolean isServed() {
        return items <= 0;
    }

    public int getTimeToServe() {
        return items;
    }
}

public class QueueSystem {
    private List<Queue<Customer>> queues;
    private int nextId;
    private Scanner scanner;

    public QueueSystem(int numQueues) {
        queues = new ArrayList<>();
        for (int i = 0; i < numQueues; i++) {
            queues.add(new LinkedList<>());
        }
        nextId = 1;
        scanner = new Scanner(System.in);
    }

    public void addCustomer() {
        // Выбираем очередь с наименьшим временем обслуживания
        int shortestQueueIndex = 0;
        int minTime = Integer.MAX_VALUE;

        for (int i = 0; i < queues.size(); i++) {
            int totalTime = 0;
            for (Customer c : queues.get(i)) {
                totalTime += c.getTimeToServe();
            }
            if (totalTime < minTime) {
                minTime = totalTime;
                shortestQueueIndex = i;
            }
        }

        Customer customer = new Customer(nextId++);
        queues.get(shortestQueueIndex).add(customer);
        System.out.println("Покупатель " + customer.getId() + " встал в очередь " +
                (shortestQueueIndex + 1));
    }

    public void serveOneStep() {
        for (int i = 0; i < queues.size(); i++) {
            Queue<Customer> queue = queues.get(i);
            if (!queue.isEmpty()) {
                Customer customer = queue.peek();
                customer.serve();

                if (customer.isServed()) {
                    queue.poll();
                    System.out.println("Покупатель " + customer.getId() +
                            " обслужен и ушёл из очереди " + (i + 1));
                }
            }
        }
    }

    public void display() {
        System.out.println("\n--- Текущее состояние очередей ---");
        for (int i = 0; i < queues.size(); i++) {
            System.out.print("Очередь " + (i + 1) + ": ");
            if (queues.get(i).isEmpty()) {
                System.out.print("пусто");
            } else {
                for (Customer c : queues.get(i)) {
                    System.out.print("[ID:" + c.getId() + "(" + c.getItems() + ")] ");
                }
            }
            System.out.println();
        }
        System.out.println("----------------------------------\n");
    }

    public void run() {
        System.out.println("Симуляция очередей в магазине");
        System.out.println("Команды:");
        System.out.println("  n - новый покупатель");
        System.out.println("  t - такт времени (обслуживание)");
        System.out.println("  s - показать очереди");
        System.out.println("  q - выход");

        while (true) {
            System.out.print("\nВведите команду: ");
            String command = scanner.nextLine().trim().toLowerCase();

            switch (command) {
                case "n":
                    addCustomer();
                    break;
                case "t":
                    serveOneStep();
                    break;
                case "s":
                    display();
                    break;
                case "q":
                    System.out.println("Программа завершена.");
                    return;
                default:
                    System.out.println("Неизвестная команда. Попробуйте снова.");
            }
        }
    }

    public static void main(String[] args) {
        QueueSystem system = new QueueSystem(3);
        system.run();
    }
}