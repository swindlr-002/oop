import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class AgriAnihanSystem {
    private final Path dataFile = Paths.get("agrianihan_data.dat").toAbsolutePath();
    private ArrayList<Farmer> registeredFarmers;
    private Scanner scanner;
    private int cropIdCounter = 100;

    public AgriAnihanSystem() {
        this.scanner = new Scanner(System.in);
        this.registeredFarmers = loadRegisteredFarmers();
        removeDuplicateRecords();
        saveRegisteredFarmers();
        for (Farmer farmer : registeredFarmers) {
            if (farmer == null) {
                continue;
            }
            for (Crop crop : farmer.getHarvestHistory()) {
                if (crop == null) {
                    continue;
                }
                try {
                    int cropNumber = Integer.parseInt(crop.getCropId().replace("CRP-", ""));
                    cropIdCounter = Math.max(cropIdCounter, cropNumber);
                } catch (NumberFormatException ignored) {
                    // Ignore legacy or externally created IDs.
                }
            }
        }
    }

    public void start() {
        boolean running = true;
        while (running) {
            System.out.println("\n==================================================");
            System.out.println("   AGRI-ANIHAN: CROP YIELD & PRICE MONITORING");
            System.out.println("==================================================");
            System.out.println("1. Register New Farmer Profile");
            System.out.println("2. Log Crop Harvest Yield");
            System.out.println("3. Display Registered Farmers & Harvest Logs");
            System.out.println("4. Generate Cooperative Analytical Report");
            System.out.println("5. Exit");
            System.out.print("Select an option (1-5): ");

            try {
                int choice = Integer.parseInt(scanner.nextLine().trim());
                switch (choice) {
                    case 1:
                        registerFarmer();
                        break;
                    case 2:
                        logHarvestYield();
                        break;
                    case 3:
                        displayFarmersAndLogs();
                        break;
                    case 4:
                        generateCooperativeReport();
                        break;
                    case 5:
                        running = false;
                        System.out.println("\nExiting Agri-Anihan System. Maraming salamat!");
                        break;
                    default:
                        System.out.println("Invalid selection. Please choose between 1 and 5.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Error: Please enter a valid numerical menu option.");
            } catch (Exception e) {
                System.out.println("An unexpected error occurred: " + e.getMessage());
            }
        }
    }

    private void registerFarmer() {
        System.out.println("\n--- REGISTER NEW FARMER ---");
        System.out.print("Enter Farmer ID (e.g., 25-0------): ");
        String farmerId = scanner.nextLine().trim();

        if (findFarmerById(farmerId) != null) {
            System.out.println("Error: A farmer with ID '" + farmerId + "' already exists!");
            return;
        }

        System.out.print("Enter Full Name: ");
        String fullName = scanner.nextLine().trim();

        System.out.print("Enter Location/Barangay: ");
        String location = scanner.nextLine().trim();

        registeredFarmers.add(new Farmer(farmerId, fullName, location));
        saveRegisteredFarmers();
        System.out.println("Farmer successfully registered!");
    }

    private void logHarvestYield() {
        System.out.println("\n--- LOG CROP HARVEST YIELD ---");
        if (registeredFarmers.isEmpty()) {
            System.out.println("No farmers registered yet. Please register a farmer first.");
            return;
        }

        System.out.print("Enter Farmer ID: ");
        String farmerId = scanner.nextLine().trim();
        Farmer farmer = findFarmerById(farmerId);

        if (farmer == null) {
            System.out.println("Error: Farmer ID not found.");
            return;
        }

        try {
            String cropId = "CRP-" + (++cropIdCounter);

            System.out.print("Enter Crop Name (e.g., Tomato, Rice, Corn): ");
            String cropName = scanner.nextLine().trim();

            System.out.print("Enter Yield Weight (in kg): ");
            double weight = Double.parseDouble(scanner.nextLine().trim());

            System.out.print("Enter Market Price per kg (PHP): ");
            double marketPrice = Double.parseDouble(scanner.nextLine().trim());

            System.out.print("Enter Official Government SRP per kg (PHP): ");
            double srp = Double.parseDouble(scanner.nextLine().trim());

            System.out.println("Select Crop Category:");
            System.out.println("1. Perishable (e.g., Vegetables, Fruits)");
            System.out.println("2. Non-Perishable (e.g., Rice, Grains, Beans)");
            System.out.print("Choice (1 or 2): ");
            int catChoice = Integer.parseInt(scanner.nextLine().trim());

            Crop crop;
            if (catChoice == 1) {
                System.out.print("Enter Estimated Shelf Life (in days): ");
                int shelfLife = Integer.parseInt(scanner.nextLine().trim());

                System.out.print("Enter Spoilage Risk Factor (e.g., 0.05 for 5% deduction): ");
                double riskFactor = Double.parseDouble(scanner.nextLine().trim());

                crop = new PerishableCrop(cropId, cropName, weight, marketPrice, srp, shelfLife, riskFactor);
            } else if (catChoice == 2) {
                System.out.print("Enter Storage Fee per kg (PHP): ");
                double storageFee = Double.parseDouble(scanner.nextLine().trim());

                System.out.print("Is this a dry good? (true/false): ");
                boolean isDry = Boolean.parseBoolean(scanner.nextLine().trim());

                crop = new NonPerishableCrop(cropId, cropName, weight, marketPrice, srp, storageFee, isDry);
            } else {
                System.out.println("Invalid category selected. Harvest log aborted.");
                return;
            }

            farmer.addCropLog(crop);
            saveRegisteredFarmers();
            System.out.println("\nHarvest yield logged successfully under Crop ID: " + cropId);
            if (crop.isExploitativePrice()) {
                System.out.println("NOTICE: Settled market price (PHP " + marketPrice + ") exceeds government SRP (PHP " + srp + ")!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Error: Invalid numeric input provided. Transaction canceled.");
        }
    }

    private void displayFarmersAndLogs() {
        System.out.println("\n--- REGISTERED FARMERS & HARVEST RECORDS ---");
        if (registeredFarmers.isEmpty()) {
            System.out.println("No farmer records found.");
            return;
        }

        for (Farmer farmer : registeredFarmers) {
            System.out.println("\n" + farmer.getFarmerDetails());
            ArrayList<Crop> crops = farmer.getHarvestHistory();
            if (crops.isEmpty()) {
                System.out.println("  └─ No harvest logs recorded.");
            } else {
                for (Crop crop : crops) {
                    System.out.println("  └─ " + crop.getCropSummary());
                    System.out.printf("     Protected Net Market Value: PHP %.2f\n", crop.computeMarketValue());
                }
                System.out.printf("  Total Protected Farmer Payout: PHP %.2f\n", farmer.calculateTotalPayout());
            }
        }
    }

    private void generateCooperativeReport() {
        System.out.println("\n==================================================");
        System.out.println("      COOPERATIVE ANALYTICAL SUPPLY SUMMARY");
        System.out.println("==================================================");

        if (registeredFarmers.isEmpty()) {
            System.out.println("No registered data available to generate a report.");
            return;
        }

        double totalCoopYieldKg = 0.0;
        double totalCoopPayout = 0.0;
        int totalHarvestEntries = 0;
        int srpViolations = 0;

        for (Farmer farmer : registeredFarmers) {
            for (Crop crop : farmer.getHarvestHistory()) {
                totalCoopYieldKg += crop.getWeightKg();
                totalCoopPayout += crop.computeMarketValue();
                totalHarvestEntries++;
                if (crop.isExploitativePrice()) {
                    srpViolations++;
                }
            }
        }

        System.out.printf("Total Registered Farmers       : %d\n", registeredFarmers.size());
        System.out.printf("Total Logged Harvest Entries   : %d\n", totalHarvestEntries);
        System.out.printf("Cumulative Community Yield     : %.2f kg\n", totalCoopYieldKg);
        System.out.printf("Total Projected Coop Payout    : PHP %.2f\n", totalCoopPayout);
        System.out.printf("SRP Over-Price Warnings        : %d\n", srpViolations);
        System.out.println("==================================================");
    }

    private Farmer findFarmerById(String farmerId) {
        for (Farmer farmer : registeredFarmers) {
            if (farmer.getFarmerId().equalsIgnoreCase(farmerId)) {
                return farmer;
            }
        }
        return null;
    }

    @SuppressWarnings("unchecked")
    private ArrayList<Farmer> loadRegisteredFarmers() {
        if (!Files.exists(dataFile)) {
            return new ArrayList<>();
        }

        try (ObjectInputStream input = new ObjectInputStream(Files.newInputStream(dataFile))) {
            Object loaded = input.readObject();
            if (loaded instanceof ArrayList<?>) {
                return (ArrayList<Farmer>) loaded;
            }
        } catch (java.io.InvalidClassException | java.lang.ClassNotFoundException e) {
            // Ignore incompatible legacy data created by an earlier application format.
        } catch (Exception e) {
            System.out.println("Warning: Could not load saved data: " + e.getMessage());
        }
        return new ArrayList<>();
    }

    private void saveRegisteredFarmers() {
        try (ObjectOutputStream output = new ObjectOutputStream(Files.newOutputStream(dataFile))) {
            output.writeObject(registeredFarmers);
        } catch (Exception e) {
            System.out.println("Error: Could not save data: " + e.getMessage());
        }
    }

    private void removeDuplicateRecords() {
        ArrayList<Farmer> uniqueFarmers = new ArrayList<>();
        ArrayList<String> farmerIds = new ArrayList<>();

        for (Farmer farmer : registeredFarmers) {
            if (farmer == null) {
                continue;
            }
            String farmerId = farmer.getFarmerId();
            if (farmerId == null) {
                continue;
            }

            String normalizedFarmerId = farmerId.trim().toLowerCase();
            if (farmerIds.contains(normalizedFarmerId)) {
                continue;
            }

            farmerIds.add(normalizedFarmerId);
            uniqueFarmers.add(farmer);

            ArrayList<Crop> uniqueCrops = new ArrayList<>();
            ArrayList<String> cropIds = new ArrayList<>();
            for (Crop crop : farmer.getHarvestHistory()) {
                String cropId = crop.getCropId();
                if (cropId == null) {
                    continue;
                }

                String normalizedCropId = cropId.trim().toLowerCase();
                if (cropIds.contains(normalizedCropId)) {
                    continue;
                }

                cropIds.add(normalizedCropId);
                uniqueCrops.add(crop);
            }

            farmer.getHarvestHistory().clear();
            for (Crop crop : uniqueCrops) {
                farmer.getHarvestHistory().add(crop);
            }
        }

        registeredFarmers = uniqueFarmers;
    }

    public static void main(String[] args) {
        new AgriAnihanSystem().start();
    }
}