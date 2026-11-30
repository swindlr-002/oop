# Agri-Anihan: Local Farmers' Crop Yield and Price Monitoring System

## 1. Project Title
Agri-Anihan: Local Farmers' Crop Yield and Price Monitoring System

## 2. Project Description
Agri-Anihan is a Java-based console application developed for local agricultural cooperatives to digitize farmer registration, systematically log crop harvest yields, and monitor market pricing against government Suggested Retail Price (SRP) benchmarks. By applying Object-Oriented Programming (OOP) principles, the system categorizes agricultural produce into perishable and non-perishable crops to compute projected payouts and generate community supply reports.

## 3. Problem Being Addressed
Local farmers in small agricultural communities often struggle to track their total harvest yields and verify official government Suggested Retail Prices (SRP). Without a structured record-keeping tool, farmers become vulnerable to unfair pricing imposed by external traders or middlemen, leading to financial instability and a lack of pricing transparency.

## 4. Project Objectives
* General Objective: To develop a Java-based console application that automates crop inventory tracking, computes protected financial market values, and enforces government Suggested Retail Price (SRP) benchmarks for agricultural cooperatives.
* Specific Objectives:
  1. Implement an interactive console menu for creating and managing structured profiles of local farmers.
  2. Design an inheritance hierarchy separating harvests into Perishable and Non-Perishable categories with distinct payout, spoilage risk, and storage computations.
  3. Generate automated analytical summaries displaying cumulative community yields, projected payouts, and SRP over-price warnings.
  4. Utilize a centralized GitHub repository for collaborative development and version control.

## 5. Target Users
* Cooperative Administrators: Operate the console terminal to register farmers, encode harvest weights, input market prices and SRP benchmarks, and generate analytical supply reports.
* Local Farmers: Beneficiaries whose personal profiles, harvest logs, and projected payouts are systematically tracked and protected by the cooperative.

## 6. Main Features
1. Farmer Registration: Registers new farmers with a unique Farmer ID, full name, and location/barangay.
2. Crop Harvest Logging: Records harvest entries linked to a Farmer ID, including crop name, yield weight (kg), market price, and official SRP.
3. Crop Category Classification: Categorizes harvests into Perishable (with shelf life and spoilage risk factors) and Non-Perishable (with storage fees and dry-good flags) types.
4. Market Price and SRP Monitoring: Automatically flags a warning whenever the entered market price exceeds the government SRP benchmark.
5. Harvest and Storage Cost Computation: Calculates projected cooperative payouts while factoring in spoilage deductions and applicable storage fees.
6. Farmer and Harvest Records Display: Lists all registered farmers and their corresponding harvest logs in an organized console view.
7. Cooperative Analytical Report Generation: Summarizes total registered farmers, total harvest entries, cumulative yield (kg), total projected payout, and SRP warning counts.

## 7. Technologies Used
* Programming Language: Java (JDK)
* Development Tools / IDEs: Visual Studio Code / Eclipse / GitHub Codespaces
* Version Control & Storage: Git, GitHub, and Java File Serialization (agrianihan_data.dat)

## 8. Team Members and Roles

| Name | SR-Code | Role |
| :--- | :--- | :--- |
| Bigyan, Julius A. | 25-03782 | Documentation |
| De Castro, Gian Rizpholine M. | 25-01757 | Project Leader |
| Salipande, Joseph Akim Zabdiel C. | 25-06058 | Lead Programmer |
| Torres, Godwin A. | 25-09205 | System / Design Lead |

## 9. OOP Concepts Demonstrated
* Classes and Objects: Uses Farmer, Crop, PerishableCrop, NonPerishableCrop, and AgriAnihanSystem classes to instantiate objects at runtime.
* Encapsulation: Protects sensitive fields (farmerID, yieldWeight, marketPricePerKg, officialSRP) using private modifiers with public getters and setters.
* Inheritance: PerishableCrop and NonPerishableCrop extend the parent Crop class to inherit shared crop properties.
* Polymorphism: Overrides payout and display methods (calculateNetMarketValue(), getCategory()) across specialized crop subclasses.
* Abstraction: Uses an abstract Crop superclass to define common attributes and enforce required computation methods across all crop types.
* Exception Handling: Implements try-catch blocks to handle invalid menu selections and non-numeric inputs safely.
* Data Handling: Utilizes Java ArrayList collections and local file serialization (agrianihan_data.dat) to store and retrieve farmer profiles and harvest records.

## 10. Instructions for Running the Program
1. Clone or download this repository (https://github.com) to your local machine, or open it directly in GitHub Codespaces.
2. Open the project folder in your preferred Java IDE (e.g., VS Code, Eclipse, or IntelliJ IDEA).
3. Locate and run the main class file AgriAnihanSystem.java.
4. Follow the on-screen console menu options (1 to 5) to register farmers, log harvests, view records, or generate the analytical report.

## 11. Sample Screenshots
(Screenshots of the running console application and project files can be found in the Output-Screenshots/ and Documentation/ folders.)
* Main Menu & Farmer Registration
* Crop Harvest Yield Logging & SRP Warning Alert
* Registered Farmers & Harvest Logs Display
* Cooperative Analytical Supply Summary

## 12. Known Limitations
* Console-Based Interface Only: Operates strictly via a text-based terminal without a Graphical User Interface (GUI).
* No External Database Management System: Saves records locally via a serialized file (agrianihan_data.dat) rather than connecting to an external relational database (e.g., MySQL or PostgreSQL).
* Static Government SRP References: Uses manually entered or built-in static SRP benchmarks rather than live online price feeds.
* Offline Single-User Simulation: Runs locally on a single machine without internet connectivity, login authentication, or external hardware sensors.

## 13. Future Improvements
* Integration of a persistent relational database (e.g., MySQL or SQLite) for multi-user cooperative access.
* Development of a Graphical User Interface (GUI) using JavaFX or Swing for improved usability.
* Implementation of file export features (CSV/PDF) for printable cooperative financial reports.

## 14. Project Contributors
* Gian Rizpholine M. De Castro – [@gian-25-01757-ctrl](https://github.com)
* Joseph Akim Zabdiel C. Salipande – [@swindlr-002](https://github.com)
* Godwin A. Torres – [25-09205](https://github.com)
* Julius A. Bigyan – [juliusbigyan00-png](https://github.com)
