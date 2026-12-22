
package com.farmer.cli;

import java.util.Scanner;
import com.farmer.service.FarmerService;

public class FarmerCLI {

    private Scanner sc = new Scanner(System.in);
    private FarmerService service = new FarmerService();

    public void start() {

        int choice;

        do {
            System.out.println("\n========== FARMER SUPPORT APP ==========");
            System.out.println("1. Register Farmer");
            System.out.println("2. Register Provider");
            System.out.println("3. Create Service Request");
            System.out.println("4. View Service Requests");
            System.out.println("5. Accept Service Request");
            System.out.println("6. Update Request Status");
            System.out.println("7. Add Market Price");
            System.out.println("8. View Market Prices");
            System.out.println("9. List Produce");
            System.out.println("10. View Produce Listings");
            System.out.println("11. Give Feedback");
            System.out.println("12. Exit");

            System.out.print("Enter your choice: ");

            while (!sc.hasNextInt()) {
                System.out.println("Please enter a valid number.");
                sc.nextLine();
                System.out.print("Enter your choice: ");
            }

            choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {

                case 1:
                    registerFarmer();
                    break;

                case 2:
                    registerProvider();
                    break;

                case 3:
                    createRequest();
                    break;

                case 4:
                    service.viewRequests();
                    break;

                case 5:
                    acceptRequest();
                    break;

                case 6:
                    updateStatus();
                    break;

                case 7:
                    addMarketPrice();
                    break;

                case 8:
                    service.viewMarketPrices();
                    break;

                case 9:
                    listProduce();
                    break;

                case 10:
                    service.viewProduce();
                    break;

                case 11:
                    giveFeedback();
                    break;

                case 12:
                    System.out.println("Thank you for using Farmer Support App!");
                    break;

                default:
                    System.out.println("Invalid choice. Try again.");
            }

        } while (choice != 12);
    }

    // 1. Register Farmer
    private void registerFarmer() {

        System.out.print("Enter Farmer Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Enter Location: ");
        String location = sc.nextLine();

        System.out.print("Enter Land Size: ");
        double landSize = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter Crops Grown: ");
        String crops = sc.nextLine();

        System.out.println(service.registerFarmer(
                name, phone, location, landSize, crops));
    }

    // 2. Register Provider
    private void registerProvider() {

        System.out.print("Enter Provider Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Phone Number: ");
        String phone = sc.nextLine();

        System.out.print("Enter Location: ");
        String location = sc.nextLine();

        System.out.print("Enter Service Skill: ");
        String skill = sc.nextLine();

        System.out.println(service.registerProvider(
                name, phone, location, skill));
    }

    // 3. Create Service Request
    private void createRequest() {

        System.out.print("Enter Farmer ID: ");
        int fid = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Service Type: ");
        String type = sc.nextLine();

        System.out.print("Enter Description: ");
        String description = sc.nextLine();

        System.out.println(service.createRequest(
                fid, type, description));
    }

    // 5. Accept Service Request
    private void acceptRequest() {

        System.out.print("Enter Request ID: ");
        int rid = sc.nextInt();

        System.out.print("Enter Provider ID: ");
        int pid = sc.nextInt();
        sc.nextLine();

        System.out.println(service.acceptRequest(rid, pid));
    }

    // 6. Update Request Status
    private void updateStatus() {

        System.out.print("Enter Request ID: ");
        int rid = sc.nextInt();
        sc.nextLine();

        System.out.println(service.updateStatus(rid));
    }

    // 7. Add Market Price
    private void addMarketPrice() {

        System.out.print("Enter Crop Name: ");
        String crop = sc.nextLine();

        System.out.print("Enter Mandi Name: ");
        String mandi = sc.nextLine();

        System.out.print("Enter Price Per Kg: ");
        double price = sc.nextDouble();
        sc.nextLine();

        System.out.print("Enter Date: ");
        String date = sc.nextLine();

        System.out.println(service.addMarketPrice(
                crop, mandi, price, date));
    }

    // 9. List Produce
    private void listProduce() {

        System.out.print("Enter Farmer ID: ");
        int fid = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Crop Name: ");
        String crop = sc.nextLine();

        System.out.print("Enter Quantity in Kg: ");
        double quantity = sc.nextDouble();

        System.out.print("Enter Expected Price Per Kg: ");
        double price = sc.nextDouble();
        sc.nextLine();

        System.out.println(service.listProduce(
                fid, crop, quantity, price));
    }

    // 11. Give Feedback
    private void giveFeedback() {

        System.out.print("Enter Request ID: ");
        int rid = sc.nextInt();

        System.out.print("Enter Rating (1-5): ");
        int rating = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Comment: ");
        String comment = sc.nextLine();

        System.out.println(service.giveFeedback(
                rid, rating, comment));
    }
}
