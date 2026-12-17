import airline_system.AirlineSystem;
import exception.DuplicateTicketException;
import exception.InvalidEmailException;
import exception.InvalidTicketException;
import exception.TicketNotFoundException;
import model.FamilyFlightTicket;
import model.FlightTicket;
import model.Option;
import model.SingleFlightTicket;
import service.NotificationService;
import service.ConsoleNotificationService;


public class Main {
    public static void main(String[] args) {
        NotificationService notificationService = new ConsoleNotificationService();
        AirlineSystem airlineSystem = new AirlineSystem(notificationService);

        Option fishDinner = new Option("Рыбный ужин", 200);
        Option meatDinner = new Option("Мясной ужин", 230);
        Option juice = new Option("Сок в дополнение к ужину", 80);
        Option lemonade = new Option("Лимонад в дополнение к ужину", 100);

        FlightTicket tick1 = new SingleFlightTicket("Петров П.П.", 2500);
        tick1.addOption(meatDinner);
        tick1.addOption(juice);

        FlightTicket tick2 = new FamilyFlightTicket("Семенов С.С.", 2000, 3);
        tick2.addOption(fishDinner);
        tick2.addOption(lemonade);

        try {
            airlineSystem.registerTicket("petr@mail.ru", tick1);
            airlineSystem.registerTicket("semenov_family@mail.ru", tick2);
        } catch (DuplicateTicketException e) {
            System.err.println("[Перехвачено исключение]: " + e.getMessage());
        }


        System.out.println("--- Запуск базы данных аэропорта ---\n");

        //------------------------------------------------------------------------
        System.out.println("=== Ситуация 1. Успешная оплата ===");
        try {
            airlineSystem.processPaymentByEmail("petr@mail.ru");
            airlineSystem.processPaymentByEmail("semenov_family@mail.ru");
        } catch (TicketNotFoundException e) {
            System.err.println("Это сообщение никто не увидит" + e.getMessage());
        }

        //------------------------------------------------------------------------
        System.out.println("=== Ситуация 2. Ввод несуществующего email ===");
        try {
            airlineSystem.processPaymentByEmail("wrong_petr@mail.ru");
        } catch (TicketNotFoundException e) {
            System.err.println("[Перехвачено исключение]: " + e.getMessage());
        }
        System.out.println("...Программа продолжила работу...");

        //------------------------------------------------------------------------
        System.out.println("=== Ситуация 3. Создание некорректной подписки (отрицательная цена) ===");
        try {
            FlightTicket wrongTicket = new SingleFlightTicket("Иванов И.И.", -2400);
        } catch (InvalidTicketException e) {
            System.err.println("[Перехвачено исключение]: " + e.getMessage());
        }

        //------------------------------------------------------------------------
        System.out.println("=== Ситуация 4. Создание некорректной подписки (пустое имя) ===");
        try {
            FlightTicket wrongTicket = new SingleFlightTicket(" ", 2400);
        } catch (InvalidTicketException e) {
            System.err.println("[Перехвачено исключение]: " + e.getMessage());
        }

        System.out.println("--- Успешное завершение работы программы");

        //------------------------------------------------------------------------
        System.out.println("=== Ситуация 5. Дублирование регистрации ===");
        try {
            airlineSystem.registerTicket("petr@mail.ru", tick1);
        } catch (DuplicateTicketException e) {
            System.err.println("[Перехвачено исключение]: " + e.getMessage());
        }

        //------------------------------------------------------------------------
        System.out.println("=== Ситуация 6. Проверка введённого email ===");
        try {
            FlightTicket tick3 = new SingleFlightTicket("Иванов И.И.", 3000);
            airlineSystem.registerTicket("petrmail.ru", tick3);
        } catch (InvalidEmailException | DuplicateTicketException e) {
            System.err.println("[Перехвачено исключение]: " + e.getMessage());
        }

        System.out.println("--- Успешное завершение работы программы");


        /*NotificationService smsService = new SmsNotification();
        NotificationService emailService = new EmailNotification();

        AirlineSystem smsAirport = new AirlineSystem(smsService);

        // Билет для одного пассажира
        FlightTicket ticketSingle = new SingleFlightTicket("Иванов И.И.", 2000);
        smsAirport.ticketPurchase(ticketSingle, "abc79819185510");

        System.out.println();

        AirlineSystem emailAirport = new AirlineSystem(emailService);

        // Билет для семьи
        FlightTicket ticketFamily = new FamilyFlightTicket("Петров П.П.", 1000,
                "comfort", 4);
        emailAirport.ticketPurchase(ticketFamily, "petrovy@");
        System.out.println();

        AirlineSystem.printGlobalStats();*/
    }
}
