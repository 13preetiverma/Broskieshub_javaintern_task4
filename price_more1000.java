import java.io.*;
public class price_more1000 {
    

    public static void main(String[] args) {
        String inputFile = "product.csv";
        String outputFile = "filtered_products.csv";

        try (
            BufferedReader br = new BufferedReader(new FileReader(inputFile));
            FileWriter fw = new FileWriter(outputFile);
        ) {
            String line;
            boolean firstLine = true;

            while ((line = br.readLine()) != null) {
                // Skip header
                if (firstLine) {
                    fw.write(line + "\n"); // copy header to new file
                    firstLine = false;
                    continue;
                }

                // Split line by comma
                String[] parts = line.split(",");
                String name = parts[0];
                double price = Double.parseDouble(parts[1]);

                // Check if price > 1000
                if (price > 1000) {
                    fw.write(name + "," + price + "\n");
                }
            }

            System.out.println("Products filtered successfully. Check 'filtered_products.csv' ");
            
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}


