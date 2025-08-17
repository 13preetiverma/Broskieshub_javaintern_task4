Read data from a file process it and write the result to another file.
A simple Java project demonstrating file input/output (I/O) and CSV file handling.
The program reads products from a CSV file, filters out those with a price greater than 1000, and writes the matching products into a new CSV file.

Features:-----
Reads product data from a CSV file using BufferedReader.
Splits each line by comma (,).
Converts price into a double.
Filters products with price > 1000.
Writes the filtered products to a new CSV file using FileWriter.
Copies the header row into the new file.
Prints a success message after processing.
