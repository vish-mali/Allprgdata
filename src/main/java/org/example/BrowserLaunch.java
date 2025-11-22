package org.example;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;



public class BrowserLaunch {
    public static void main(String[] args) {
        Playwright playwright = Playwright.create();

        // Step 2: Launch Chromium browser (you can also use .firefox() or .webkit())
        Browser browser = playwright.chromium().launch(
                new BrowserType.LaunchOptions().setHeadless(false)  // set true for headless mode
        );

        // Step 3: Open a new browser page
        Page page = browser.newPage();

        // Step 4: Navigate to website
        page.navigate("https://www.google.com");
        System.out.println("Launch Success");


    }


}
