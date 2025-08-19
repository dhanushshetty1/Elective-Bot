package com.ticketbot.autobooker;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class ElectiveBot {
    public static void main(String[] args) throws InterruptedException {
        System.setProperty("webdriver.chrome.driver", "E:\\chromedriver-win64\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        
        // ❌ Disable implicit wait to avoid delays
        driver.manage().timeouts().implicitlyWait(java.time.Duration.ofMillis(0));

        driver.get("https://ioncudos.in/vvce_lms_student/student_course_registration");

        System.out.println("🔑 Please log in manually within 30 seconds...");
        Thread.sleep(30000); // Manual login window

        String electiveLabel = "Artificial Intelligence"; // 🧠 Set your elective here
        boolean selected = false;
        int attempt = 0;

        try {
            // Select curriculum once
            Select curriculum = new Select(driver.findElement(By.id("curriculum")));
            curriculum.selectByVisibleText("B.E. in CSE 2022-2026");

            // Prepare term dropdown
            Select termDropdown = new Select(driver.findElement(By.id("term")));

            // Loop until elective is selected
            while (!selected && attempt < 1000) {
                attempt++;
                System.out.println("🔁 Attempt #" + attempt);

                // Toggle term: 6 → 7
                try {
                    termDropdown.selectByVisibleText("6 - Semester");
                    Thread.sleep(30); // small gap to trigger DOM refresh
                    termDropdown.selectByVisibleText("7 - Semester");
                } catch (Exception e) {
                    System.out.println("⚠️ Term switch failed, retrying...");
                    continue;
                }

                // Try to find and select elective immediately
                try {
                    WebElement checkbox = driver.findElement(By.xpath(
                        "//label[contains(text(),'" + electiveLabel + "')]/preceding-sibling::input"));

                    if (checkbox.isEnabled() && !checkbox.isSelected()) {
                        checkbox.click();
                        System.out.println("✅ Elective selected: " + electiveLabel);

                        // 🚀 Submit
                        WebElement submitBtn = driver.findElement(
                            By.xpath("//button[contains(text(),'Submit')]"));
                        submitBtn.click();
                        System.out.println("🚀 Submitted successfully!");
                        selected = true;
                        break;
                    }
                } catch (NoSuchElementException | ElementClickInterceptedException e) {
                    // Elective not found or not clickable yet — retry
                }

                // 🚫 No sleep — immediate next attempt
            }

            if (!selected) {
                System.out.println("❌ Elective not found after " + attempt + " attempts.");
            }

        } catch (Exception e) {
            System.out.println("⚠️ Fatal error: " + e.getMessage());
            e.printStackTrace();
        }

        // Optionally: driver.quit();
    }
}
