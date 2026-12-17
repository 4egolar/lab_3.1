package model;

public class Baggage {
    private double weight;
    private double registerBaggageModifier;
    private double registerBasePrice;

    public Baggage(double weight, double registerBasePrice) {
        setWeight(weight);
        setRegisterBaggageModifier( registerBaggageModifier );
        setRegisterBasePrice( registerBasePrice );
    }

    public double getWeight() {
        return weight;
    }

    public double getRegisterBaggageModifier() {
        return registerBaggageModifier;
    }

    public double getRegisterBasePrice() { return registerBasePrice; }

    public void setWeight(double weight) {
        if (weight >= 0) {
            this.weight = weight;
        } else {
            this.weight = 0;
        }
    }

    public void setRegisterBaggageModifier(double registerBaggageModifier) {
        if (weight > 23) {
            this.registerBaggageModifier = 2;
        } else {
            this.registerBaggageModifier = 1;
        }
    }

    public void setRegisterBasePrice(double registerBasePrice) {
        if (registerBasePrice > 0) {
            this.registerBasePrice = registerBasePrice;
        } else {
            this.registerBasePrice = 0;
        }
    }
}
