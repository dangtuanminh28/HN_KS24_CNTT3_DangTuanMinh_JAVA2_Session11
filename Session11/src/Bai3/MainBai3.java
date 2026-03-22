package Bai3;

public class MainBai3 {
    public static void main() {
        BedService bedService = new BedService();

        System.out.println("--- Giường hợp lệ ---");
        bedService.updateBedStatus("Bed_001");

        System.out.println("--- Giường ko hợp lệ ---");
        bedService.updateBedStatus("Bed_999");
    }
}

