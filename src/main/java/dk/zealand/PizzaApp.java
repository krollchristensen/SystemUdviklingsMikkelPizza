package dk.zealand;

import java.io.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class PizzaApp {

    static Scanner scanner = new Scanner(System.in);

    static String[] pizzaNames = {
            "Margherita", "Pepperoni", "Hawaii", "Vesuvio", "Vegetar"
    };

    static double[] pizzaPrices = {
            60.0, 75.0, 80.0, 78.0, 70.0
    };

    static String[] extraNames = {
            "Ekstra ost", "Bacon", "Chili", "Dressing"
    };

    static double[] extraPrices = {
            10.0, 15.0, 5.0, 8.0
    };

    static List<String> currentOrderLines = new ArrayList<>();
    static double currentOrderTotal = 0.0;
    static String currentCustomerName = "";
    static String currentCustomerPhone = "";

    public static void main(String[] args) {
        System.out.println("Velkommen til pizza bestillingssystemet");

        boolean running = true;

        while (running) {
            printMainMenu();
            String choice = scanner.nextLine();

            if (choice.equals("1")) {
                showPizzaMenu();
            } else if (choice.equals("2")) {
                createOrder();
            } else if (choice.equals("3")) {
                showCurrentOrder();
            } else if (choice.equals("4")) {
                saveOrderToFile();
            } else if (choice.equals("5")) {
                showSavedOrders();
            } else if (choice.equals("6")) {
                running = false;
                System.out.println("Programmet lukker");
            } else {
                System.out.println("Ugyldigt valg");
            }
        }
    }

    static void printMainMenu() {
        System.out.println();
        System.out.println("1. Se pizza menu");
        System.out.println("2. Opret ordre");
        System.out.println("3. Vis nuværende ordre");
        System.out.println("4. Gem ordre");
        System.out.println("5. Se gemte ordrer");
        System.out.println("6. Afslut");
        System.out.print("Vælg: ");
    }

    static void showPizzaMenu() {
        System.out.println();
        System.out.println("Pizza menu");
        for (int i = 0; i < pizzaNames.length; i++) {
            System.out.println((i + 1) + ". " + pizzaNames[i] + " - " + pizzaPrices[i] + " kr.");
        }

        System.out.println();
        System.out.println("Ekstra toppings");
        for (int i = 0; i < extraNames.length; i++) {
            System.out.println((i + 1) + ". " + extraNames[i] + " - " + extraPrices[i] + " kr.");
        }
    }

    static void createOrder() {
        System.out.println();
        System.out.println("Opret ordre");

        System.out.print("Kundens navn: ");
        currentCustomerName = scanner.nextLine();

        System.out.print("Telefonnummer: ");
        currentCustomerPhone = scanner.nextLine();

        boolean adding = true;

        while (adding) {
            System.out.println();
            System.out.println("Vælg pizza");
            for (int i = 0; i < pizzaNames.length; i++) {
                System.out.println((i + 1) + ". " + pizzaNames[i] + " - " + pizzaPrices[i] + " kr.");
            }
            System.out.println("0. Tilbage");

            System.out.print("Dit valg: ");
            String pizzaChoice = scanner.nextLine();

            if (pizzaChoice.equals("0")) {
                adding = false;
            } else {
                int pizzaIndex = Integer.parseInt(pizzaChoice) - 1;

                if (pizzaIndex >= 0 && pizzaIndex < pizzaNames.length) {
                    String selectedPizzaName = pizzaNames[pizzaIndex];
                    double selectedPizzaPrice = pizzaPrices[pizzaIndex];

                    String line = selectedPizzaName + " - " + selectedPizzaPrice + " kr.";
                    currentOrderLines.add(line);
                    currentOrderTotal += selectedPizzaPrice;

                    System.out.println("Vil du tilføje ekstra toppings til denne pizza? (ja/nej)");
                    String addExtra = scanner.nextLine();

                    if (addExtra.equalsIgnoreCase("ja")) {
                        boolean extraLoop = true;

                        while (extraLoop) {
                            System.out.println("Vælg ekstra topping");
                            for (int i = 0; i < extraNames.length; i++) {
                                System.out.println((i + 1) + ". " + extraNames[i] + " - " + extraPrices[i] + " kr.");
                            }
                            System.out.println("0. Færdig med toppings");

                            System.out.print("Dit valg: ");
                            String extraChoice = scanner.nextLine();

                            if (extraChoice.equals("0")) {
                                extraLoop = false;
                            } else {
                                int extraIndex = Integer.parseInt(extraChoice) - 1;

                                if (extraIndex >= 0 && extraIndex < extraNames.length) {
                                    String extraLine = "  + " + extraNames[extraIndex] + " - " + extraPrices[extraIndex] + " kr.";
                                    currentOrderLines.add(extraLine);
                                    currentOrderTotal += extraPrices[extraIndex];
                                    System.out.println("Topping tilføjet");
                                } else {
                                    System.out.println("Ugyldigt valg");
                                }
                            }
                        }
                    }

                    System.out.println("Vil du tilføje endnu en pizza? (ja/nej)");
                    String more = scanner.nextLine();
                    if (!more.equalsIgnoreCase("ja")) {
                        adding = false;
                    }
                } else {
                    System.out.println("Ugyldigt valg");
                }
            }
        }

        if (currentOrderTotal > 300) {
            System.out.println("Du får 10% rabat fordi ordren er over 300 kr.");
            currentOrderTotal = currentOrderTotal * 0.9;
        }

        if (currentCustomerPhone.startsWith("42")) {
            System.out.println("Specialrabat på 5 kr. fordi telefonnummer starter med 42");
            currentOrderTotal = currentOrderTotal - 5;
        }

        System.out.println("Ordren er oprettet");
    }

    static void showCurrentOrder() {
        System.out.println();
        System.out.println("Nuværende ordre");

        if (currentOrderLines.isEmpty()) {
            System.out.println("Ingen varer i ordren");
            return;
        }

        System.out.println("Kunde: " + currentCustomerName);
        System.out.println("Telefon: " + currentCustomerPhone);

        for (String line : currentOrderLines) {
            System.out.println(line);
        }

        System.out.println("Samlet pris: " + currentOrderTotal + " kr.");
    }

    static void saveOrderToFile() {
        if (currentOrderLines.isEmpty()) {
            System.out.println("Der er ingen ordre at gemme");
            return;
        }

        try {
            FileWriter fw = new FileWriter("orders.txt", true);
            BufferedWriter bw = new BufferedWriter(fw);

            bw.write("----- ordre -----");
            bw.newLine();
            bw.write("Tid: " + LocalDateTime.now());
            bw.newLine();
            bw.write("Kunde: " + currentCustomerName);
            bw.newLine();
            bw.write("Telefon: " + currentCustomerPhone);
            bw.newLine();

            for (String line : currentOrderLines) {
                bw.write(line);
                bw.newLine();
            }

            bw.write("Total: " + currentOrderTotal + " kr.");
            bw.newLine();
            bw.write("-----------------");
            bw.newLine();
            bw.newLine();

            bw.close();
            fw.close();

            System.out.println("Ordren blev gemt");

            currentOrderLines.clear();
            currentOrderTotal = 0.0;
            currentCustomerName = "";
            currentCustomerPhone = "";

        } catch (Exception e) {
            System.out.println("Fejl ved gemning");
            System.out.println(e.getMessage());
        }
    }

    static void showSavedOrders() {
        System.out.println();
        System.out.println("Gemte ordrer");

        try {
            BufferedReader br = new BufferedReader(new FileReader("orders.txt"));
            String line = br.readLine();

            while (line != null) {
                System.out.println(line);
                line = br.readLine();
            }

            br.close();
        } catch (Exception e) {
            System.out.println("Kunne ikke læse ordrer");
        }
    }
}