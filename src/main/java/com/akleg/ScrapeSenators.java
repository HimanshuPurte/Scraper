package com.akleg;

import com.microsoft.playwright.*;
import com.microsoft.playwright.options.LoadState;
import java.util.*;
import java.io.FileWriter;
import java.io.IOException;

public class ScrapeSenators {
    public static void main(String[] args) {
        try (Playwright playwright = Playwright.create()) {
            Browser browser = playwright.chromium().launch(
                    new BrowserType.LaunchOptions().setHeadless(false)); // set false to debug visually
            Page page = browser.newPage();

            System.out.println("Navigating to https://www.akleg.gov/senate.php ...");
            page.navigate("https://akleg.gov/senate.php");
            page.waitForLoadState(LoadState.NETWORKIDLE);

            // Wait for the description-holder divs
            page.waitForSelector("div.description-holder", 
                new Page.WaitForSelectorOptions().setTimeout(90000)); // give 90s to ensure loading

            List<ElementHandle> senators = page.querySelectorAll("div.description-holder");
            System.out.println("Found " + senators.size() + " senators.");

            List<Map<String, String>> senatorDataList = new ArrayList<>();

            for (ElementHandle senator : senators) {
                String name = textOrEmpty(senator, ".name");
                String position = textOrEmpty(senator, ".position");
                String district = textOrEmpty(senator, "li:nth-child(1) span");
                String party = textOrEmpty(senator, "li:nth-child(2) span");
                String city = textOrEmpty(senator, "li:nth-child(3) span");

                Map<String, String> data = new LinkedHashMap<>();
                data.put("name", name);
                data.put("position", position);
                data.put("district", district);
                data.put("party", party);
                data.put("city", city);

                senatorDataList.add(data);
            }

            // Print data
            senatorDataList.forEach(System.out::println);

            // Write JSON
            try (FileWriter fw = new FileWriter("senators.json")) {
                fw.write(toJson(senatorDataList));
            }

            System.out.println("✅ Data written to senators.json");
            browser.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static String textOrEmpty(ElementHandle el, String selector) {
        ElementHandle target = el.querySelector(selector);
        return target != null ? target.innerText().trim() : "";
    }

    private static String toJson(List<Map<String, String>> data) {
        StringBuilder sb = new StringBuilder("[\n");
        for (int i = 0; i < data.size(); i++) {
            sb.append("  {");
            int j = 0;
            for (Map.Entry<String, String> entry : data.get(i).entrySet()) {
                sb.append("\"").append(entry.getKey()).append("\": ")
                  .append("\"").append(entry.getValue().replace("\"", "\\\"")).append("\"");
                if (j++ < data.get(i).size() - 1) sb.append(", ");
            }
            sb.append("}");
            if (i < data.size() - 1) sb.append(",\n");
        }
        sb.append("\n]");
        return sb.toString();
    }
}
