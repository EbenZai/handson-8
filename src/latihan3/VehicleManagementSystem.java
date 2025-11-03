package latihan3;

public class VehicleManagementSystem {
    public static void main(String[] args) {
        /*
         * REAL-WORLD PROJECT: Vehicle Rental Management System
         *
         * Deskripsi: Sistem untuk mengelola rental kendaraan dengan berbagai
         * tipe kendaraan dan perhitungan biaya rental yang berbeda.
         */

        // ===== SETUP RENTAL SYSTEM =====
        System.out.println("=== VEHICLE RENTAL MANAGEMENT SYSTEM ===\n");

        // Latihan 1: Create vehicle fleet
        // - Buat 3 Mobil: Toyota Avanza, Honda Jazz, Suzuki Ertiga
        // - Buat 2 Motor: Honda Beat, Yamaha NMAX
        // - Set harga rental per hari untuk masing-masing
        Car avanza = new Car("Toyota", "Avanza", 2022, "B 1234 CD", 300000, 7, "Manual", true);
        Car jazz = new Car("Honda", "Jazz", 2021, "B 5678 EF", 350000, 5, "Automatic", true);
        Car ertiga = new Car("Suzuki", "Ertiga", 2023, "B 9012 GH", 320000, 7, "Manual", true);

        Motorcycle beat = new Motorcycle("Honda", "Beat", 2022, "B 3456 IJ", 80000, "Matic", 110);
        Motorcycle nmax = new Motorcycle("Yamaha", "NMAX", 2023, "B 7890 KL", 120000, "Matic", 155);
        Vehicle[] fleet = {avanza,jazz,ertiga,beat,nmax};
        System.out.println("Fleet created: " + fleet.length+"vehicles\n");
        // Ekspektasi Output:
        // Fleet created: 5 vehicles

        // Latihan 2: Display all vehicles
        // - Loop semua kendaraan
        // - Display info lengkap masing-masing
        System.out.println("===ALL VEHICLES===");
        for (Vehicle vehicle : fleet){
            vehicle.displayInfo();
            System.out.println();
        }

        // Ekspektasi Output:
        // [Info detail untuk setiap kendaraan]

        // Latihan 3: Rent a vehicle
        // - Customer "Andi" rental Toyota Avanza selama 3 hari
        // - Calculate total biaya
        // - Display rental details
        System.out.println("=== RENTAL TRANSACTION ===");
        RentalTransaction rental1 = new RentalTransaction("Andi", avanza, 3);
        rental1.displayRentalDetails();
        System.out.println();
        // Ekspektasi Output:
        // Rental untuk: Andi
        // Kendaraan: Toyota Avanza (Mobil)
        // Durasi: 3 hari
        // Biaya per hari: Rp 300,000
        // Total biaya: Rp 900,000

        // Latihan 4: Calculate monthly revenue
        // - Rent beberapa kendaraan
        // - Calculate total revenue bulan ini
        RentalTransaction rental2 = new RentalTransaction("eben", jazz, 5);
        RentalTransaction rental3 = new RentalTransaction("josef", ertiga, 4);
        RentalTransaction rental4 = new RentalTransaction("saroha", beat, 2);
        RentalTransaction rental5 = new RentalTransaction("king", nmax, 3);
        double totalRevenue = rental1.getTotalBiaya() + rental2.getTotalBiaya() + rental3.getTotalBiaya()+ rental4.getTotalBiaya() + rental5.getTotalBiaya();
        System.out.println("Total reveune bulan ini: Rp " + String.format("%,.0f", totalRevenue) + "\n");

        // Ekspektasi Output:
        // Total revenue bulan ini: Rp 5,400,000

        // Latihan 5: Vehicle maintenance
        // - Mark beberapa kendaraan sebagai "under maintenance"
        // - Display available vehicles only
        avanza.setTersedia(false);
        beat.setTersedia(false);
        int available = 0;
        int maintenance = 0;
        for (Vehicle vehicle : fleet) {
            if (vehicle.isTersedia()) {
                available++;
            } else {
                maintenance++;
            }
        }
        System.out.println("Available vehicles: " + available);
        System.out.println("Under maintenance: " + maintenance + "\n");


        // Ekspektasi Output:
        // Available vehicles: 3
        // Under maintenance: 2

        // Latihan 6: Find vehicles by criteria
        // - Find all Mobil dengan harga < Rp 350,000/hari
        // - Find all Motor jenis "matic"
        int countMobilMurah= 0;
        int countMotorMatic=0;
        for (Vehicle vehicle : fleet) {
            if (vehicle instanceof Car && vehicle.hargaRentalPerHari < 350000) {
                countMobilMurah++;
            }
            if (vehicle instanceof Motorcycle) {
                Motorcycle motor = (Motorcycle) vehicle;
                countMotorMatic++;
            }
        }
        System.out.println("Found " + countMobilMurah + " Mobil sesuai kriteria");
        System.out.println("Found " + countMotorMatic + " Motor matic\n");

        // Ekspektasi Output:
        // Found 2 Mobil sesuai kriteria
        // Found 1 Motor matic

        // Latihan 7: Generate rental report
        // - Display summary rental bulan ini
        // - Group by vehicle type
        // - Show total revenue per type
        System.out.println("=== RENTAL REPORT ===");
        RentalTransaction[] allRentals={rental1,rental2,rental3,rental4,rental5};
        double mobilRevenue=0;
        double motorRevenue=0;
        int mobilCount=0;
        int motorCount=0;
        for (RentalTransaction rental : allRentals) {
            if (rental.getKendaraan() instanceof Car) {
                mobilRevenue += rental.getTotalBiaya();
                mobilCount++;
            } else {
                motorRevenue += rental.getTotalBiaya();
                motorCount++;
            }
        }

        System.out.println("Mobil: " + mobilCount + " rentals, Rp " + String.format("%,.0f", mobilRevenue));
        System.out.println("Motor: " + motorCount + " rentals, Rp " + String.format("%,.0f", motorRevenue));
        System.out.println("Total: Rp " + String.format("%,.0f", (mobilRevenue + motorRevenue)));

        // Ekspektasi Output:
        // === RENTAL REPORT ===
        // Mobil: 15 rentals, Rp 4,200,000
        // Motor: 8 rentals, Rp 1,200,000
        // Total: Rp 5,400,000
    }
}

