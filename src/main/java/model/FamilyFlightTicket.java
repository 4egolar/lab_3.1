package model;

public class FamilyFlightTicket extends FlightTicket {
    private final int familyMembersCount;

    public FamilyFlightTicket(String ownerName, double baseTicketPrice, int familyMembersCount) {//String planName) {
        super(ownerName, baseTicketPrice); //planName);
        this.familyMembersCount = Math.max(2, familyMembersCount);
    }

    @Override
    public double calculateFinalPrice() {
        double totalPrice = getBaseTicketPrice();
        for (Option option : getAppliedOptions()) {
            totalPrice += option.getPrice();
        }

        return totalPrice * familyMembersCount;

        /*final double planModifier = switch(getPlanName()) {
            case "ECONOMY" -> 1;
            case "COMFORT" -> 1.3;
            case "BUSINESS" -> 2;
            default -> {
                //System.out.println("[Система] Неизвестный тариф. Применен коэффициент тарифа 'ЭКОНОМ'.");
                yield 1;
            }
        };*/

        /*double finalPrice = (getBaseTicketPrice() * planModifier) * familyMembersCount;
        return finalPrice;*/
    }
}