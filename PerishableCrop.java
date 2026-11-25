public class PerishableCrop extends Crop {
    private static final long serialVersionUID = 1L;
    private int shelfLifeDays;
    private double spoilageRiskFactor;
    public PerishableCrop(String cropId, String name, double weightKg, double marketPricePerKg, double governmentSRP, int shelfLifeDays, double spoilageRiskFactor) {
        super(cropId, name, weightKg, marketPricePerKg, governmentSRP);
        this.shelfLifeDays = shelfLifeDays;
        this.spoilageRiskFactor = spoilageRiskFactor;
    }

    @Override
    public double computeMarketValue() {
        double rawValue = getWeightKg() * getMarketPricePerKg();
        double spoilageDeduction = rawValue * spoilageRiskFactor;
        return rawValue - spoilageDeduction;
    }

    public int getShelfLifeDays() { return shelfLifeDays; }
    public double getSpoilageRiskFactor() { return spoilageRiskFactor; }
}