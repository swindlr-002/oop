import java.io.Serializable;

public abstract class Crop implements Serializable {
    private static final long serialVersionUID = 1L;
    protected String cropId;
    protected String name;
    protected double weightKg;
    protected double marketPricePerKg;
    protected double governmentSRP;

    public Crop(String cropId, String name, double weightKg, double marketPricePerKg, double governmentSRP) {
        this.cropId = cropId;
        this.name = name;
        this.weightKg = weightKg;
        this.marketPricePerKg = marketPricePerKg;
        this.governmentSRP = governmentSRP;
    }

    public abstract double computeMarketValue();

    public boolean isExploitativePrice() {
        return this.marketPricePerKg > this.governmentSRP;
    }

    public String getCropId() { return cropId; }
    public String getName() { return name; }
    public double getWeightKg() { return weightKg; }
    public double getMarketPricePerKg() { return marketPricePerKg; }
    public double getGovernmentSRP() { return governmentSRP; }

    public String getCropSummary() {
        String srpWarning = isExploitativePrice() ? " [WARNING: Exceeds Government SRP!]" : " [SRP Compliant]";
        return String.format("ID: %s | Crop: %s | Weight: %.2f kg | Market Price: PHP %.2f/kg (SRP: PHP %.2f)%s",
                cropId, name, weightKg, marketPricePerKg, governmentSRP, srpWarning);
    }
}