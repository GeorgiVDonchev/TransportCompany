public enum typeOfFreight {
    PEOPLE(1), ITEMS(1.2);
    private double multiplier;

    typeOfFreight(double multiplier) {
        this.multiplier = multiplier;
    }

    public double getMultiplier() {
        return multiplier;
    }

    public void setMultiplier(double multiplier) {
        this.multiplier = multiplier;
    }
}
