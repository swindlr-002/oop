import java.io.Serializable;
import java.util.ArrayList;

public class Farmer implements Serializable {
    private static final long serialVersionUID = 1L;
    private String farmerId;
    private String fullName;
    private String location;
    private ArrayList<Crop> harvestHistory;
    public Farmer(String farmerId, String fullName, String location) {
        this.farmerId = farmerId;
        this.fullName = fullName;
        this.location = location;
        this.harvestHistory = new ArrayList<>();
    }

    public void addCropLog(Crop crop) {
        for (Crop existing : harvestHistory) {
            if (existing.getCropId().equalsIgnoreCase(crop.getCropId())) {
                return;
            }
        }
        harvestHistory.add(crop);
    }

    public double calculateTotalPayout() {
        double totalPayout = 0.0;
        for (Crop crop : harvestHistory) {
            totalPayout += crop.computeMarketValue();
        }
        return totalPayout;
    }

    public String getFarmerDetails() {
        return String.format("Farmer ID: %s | Name: %s | Location: %s | Total Harvest Logs: %d",
                farmerId, fullName, location, harvestHistory.size());
    }

    public String getFarmerId() { return farmerId; }
    public void setFarmerId(String farmerId) { this.farmerId = farmerId; }

    public String getFullName() { return fullName; }
    public void setFullName(String fullName) { this.fullName = fullName; }

    public String getLocation() { return location; }
    public void setLocation(String location) { this.location = location; }

    public ArrayList<Crop> getHarvestHistory() { return harvestHistory; }
}