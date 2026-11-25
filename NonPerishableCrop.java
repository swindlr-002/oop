public class NonPerishableCrop extends Crop {
    private static final long serialVersionUID = 1L;
    private double storageFeePerKg;
    private boolean isDryGoods;

    public NonPerishableCrop(String cropId, String name, double weightKg, double marketPricePerKg, double governmentSRP, double storageFeePerKg, boolean isDryGoods) {
        super(cropId, name, weightKg, marketPricePerKg, governmentSRP);
        this.storageFeePerKg = storageFeePerKg;
        this.isDryGoods = isDryGoods;
    }

    @Override
    public double computeMarketValue() {
        double rawValue = getWeightKg() * getMarketPricePerKg();
        double totalStorageFee = getWeightKg() * storageFeePerKg;
        return rawValue - totalStorageFee;
    }

    public double getStorageFeePerKg() { return storageFeePerKg; }
    public boolean isDryGoods() { return isDryGoods; }
}