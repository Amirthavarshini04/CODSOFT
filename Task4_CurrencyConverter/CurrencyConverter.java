import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Scanner;

public class CurrencyConverter {

    static final String API_KEY = "a604bc98d76147943b8b55f4";
    static final String API_URL = "https://v6.exchangerate-api.com/v6/" + API_KEY + "/latest/";

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║       CURRENCY CONVERTER 💱              ║");
        System.out.println("╚══════════════════════════════════════════╝");

        System.out.print("\nEnter base currency (e.g. USD, INR, EUR): ");
        String baseCurrency = scanner.next().trim().toUpperCase();

        System.out.print("Enter target currency (e.g. USD, INR, EUR): ");
        String targetCurrency = scanner.next().trim().toUpperCase();

        System.out.print("Enter amount to convert: ");
        double amount;
        try {
            amount = Double.parseDouble(scanner.next().trim());
        } catch (NumberFormatException e) {
            System.out.println("❌ Invalid amount!");
            return;
        }

        System.out.println("\n⏳ Fetching live exchange rates...");

        try {
            double rate = getExchangeRate(baseCurrency, targetCurrency);
            if (rate == -1) {
                System.out.println("❌ Could not fetch exchange rate. Check currency codes!");
                return;
            }

            double convertedAmount = amount * rate;

            System.out.println("\n╔══════════════════════════════════════════╗");
            System.out.println("║              RESULT 💰                   ║");
            System.out.println("╠══════════════════════════════════════════╣");
            System.out.printf( "║  Amount        : %.2f %s%n", amount, baseCurrency);
            System.out.printf( "║  Exchange Rate : 1 %s = %.4f %s%n", baseCurrency, rate, targetCurrency);
            System.out.printf( "║  Converted     : %.2f %s%n", convertedAmount, targetCurrency);
            System.out.println("╚══════════════════════════════════════════╝");

        } catch (Exception e) {
            System.out.println("❌ Error: " + e.getMessage());
        }

        scanner.close();
    }

    static double getExchangeRate(String base, String target) throws Exception {
        String urlString = API_URL + base;
        URL url = new URL(urlString);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");

        int responseCode = conn.getResponseCode();
        if (responseCode != 200) {
            return -1;
        }

        BufferedReader reader = new BufferedReader(new InputStreamReader(conn.getInputStream()));
        StringBuilder response = new StringBuilder();
        String line;
        while ((line = reader.readLine()) != null) {
            response.append(line);
        }
        reader.close();

        String json = response.toString();

        // Check if result is success
        if (!json.contains("\"result\":\"success\"")) {
            return -1;
        }

        // Parse target currency rate from JSON
        String searchKey = "\"" + target + "\":";
        int index = json.indexOf(searchKey);
        if (index == -1) {
            return -1;
        }

        int start = index + searchKey.length();
        int end = json.indexOf(",", start);
        if (end == -1) {
            end = json.indexOf("}", start);
        }

        String rateStr = json.substring(start, end).trim();
        return Double.parseDouble(rateStr);
    }
}