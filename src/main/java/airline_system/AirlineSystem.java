package airline_system;

import exception.DuplicateTicketException;
import exception.InvalidEmailException;
import model.FlightTicket;
import service.NotificationService;
import exception.TicketNotFoundException;

import java.util.HashMap;
import java.util.Map;

public class AirlineSystem {
    //private static int totalTicketsCount = 0;
    //private static double totalRevenue = 0;

    private final Map<String, FlightTicket> database = new HashMap<>();

    private static NotificationService notificationService;

    public AirlineSystem(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    public void registerTicket(String email, FlightTicket ticket) throws DuplicateTicketException, InvalidEmailException {
        if (database.containsKey(email)) {
            throw new DuplicateTicketException("Пользователь с email " + email + " уже зарегистрирован в системе");
        }
        if (!email.matches("^[a-zA-Z0-9._]+@[a-zA-Z0-9-]+\\.[a-zA-Z]{2,}$")) {
            throw new InvalidEmailException("Введённый email " + email + " некорректен");
        }
        database.put(email, ticket);
    }

    public void processPaymentByEmail(String email) throws TicketNotFoundException {
        FlightTicket ticket = database.get(email);

        if(ticket == null) {
            throw new TicketNotFoundException("Пользователь с email " + email + " не зарегестрирован в базе данных аэропорта");
        }

        double finalPrice = ticket.calculateFinalPrice();
        String message = String.format("Пассажир: %s. Успешная оплата. Итоговая сумма: %.2f руб.",
                ticket.getOwnerName(), finalPrice);

        notificationService.sendNotification(message, email);
    }
    /*public static void ticketPurchase(FlightTicket ticket, String contact) {
        double finalPrice = ticket.calculateFinalPrice();

        //totalRevenue += finalPrice;
        //totalTicketsCount++;

        String message = String.format("Билет оплачен. Тариф: [%s]. Списано: %.2f руб.", ticket.getPlanName(), finalPrice);

        notificationService.sendNotification(message, contact);

        /*if (ticket.getRegisterBaggage() != null) {
            System.out.printf ("\n--- Зарегистрирован багаж. Вес: %.2f (базовая стоимость услуги: %.2f руб).",
                    ticket.getRegisterBaggage().getWeight(), ticket.getRegisterBaggage().getRegisterBasePrice());
            if (ticket.getRegisterBaggage().getRegisterBaggageModifier() == 2) {
                System.out.println("\n--- Внимание! Вес багажа превышает 23 кг. Цена билета удвоена!");
            }
        }
    }

    public static void printGlobalStats() {
        System.out.println("\n==================================================");
        System.out.println("          ГЛОБАЛЬНАЯ СТАТИСТИКА АЭРОПОРТА           ");
        System.out.println("====================================================");
        System.out.println("Всего куплено билетов: " + totalTicketsCount);
        System.out.println("Общая выручка: " + totalRevenue + " руб.");
        System.out.println("====================================================");
    }

    public static int getTotalTicketsCount() { return totalTicketsCount; }
    public static double getTotalRevenue() { return totalRevenue; }*/
}
