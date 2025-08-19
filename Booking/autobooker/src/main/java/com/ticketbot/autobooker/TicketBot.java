package com.ticketbot.autobooker;

import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import java.io.IOException;

public class TicketBot {

    public static void main(String[] args) throws InterruptedException {
        String url = "https://httpbin.org/html"; // pretend this is a ticket site

        System.out.println("🔄 Checking ticket availability...");

        while (true) {
            try {
                boolean available = isTicketAvailable(url);
                if (available) {
                    System.out.println("🎫 Ticket is available! Booking now...");
                    // Simulate booking step here
                    break;
                } else {
                    System.out.println("❌ Not yet available. Will retry...");
                }
            } catch (IOException e) {
                System.out.println("⚠️ Error checking availability: " + e.getMessage());
            }

            Thread.sleep(3000); // Wait 3 seconds before retry
        }
    }

    public static boolean isTicketAvailable(String url) throws IOException {
        Document doc = Jsoup.connect(url).get();
        // In real site: search for "Book Now" or a button element
        return doc.text().contains("Herman Melville"); // just a dummy string on that page
    }
}