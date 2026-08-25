import java.util.Scanner;
import java.util.ArrayList;

/*
 * Products class is the inventory class that manages the products
 * It contains all the methods required by this application
 */
public class Products 
{
    private final Scanner insert = new Scanner(System.in);
    private final ArrayList<ReportData> products = new ArrayList<>();

    // Displays menu choices and routes execution using if-else logic
    public void displayMenu()
    {
        System.out.println("Please select one of the following menu items:");
        System.out.println("(1) Capture a new product.");
        System.out.println("(2) Search for a product.");
        System.out.println("(3) Update a product.");
        System.out.println("(4) Delete a product.");
        System.out.println("(5) Print Report.");
        System.out.println("(6) Exit Application.");

        int option = insert.nextInt();
        insert.nextLine(); // Clears the buffer

        if (option == 1)
        {
            saveProduct();
        }
        else if (option == 2)
        {
            System.out.print("Enter the product code: ");
            String searchCode = insert.nextLine();
            displayProduct(searchCode);
        }
        else if (option == 3)
        {
            System.out.print("Enter the product code: ");
            String searchCode = insert.nextLine();
            updateProduct(searchCode);
        }
        else if (option == 4)
        {
            System.out.print("Enter the product code: ");
            String searchCode = insert.nextLine();
            deleteProduct(searchCode);
        }
        else if (option == 5)
        {
            displayReport();
        }
        else if (option == 6)
        {
            // Exiting method already handles this choice 
        }
        else
        {
            System.out.println("Invalid Input");
        }
    }

    // Saves product object to the arraylist
    public void saveProduct()
    {
        products.add(captureProduct());
        System.out.println("Products details has been saved successfully!!!");
    }

    // Asks the user for details and returns new ReportData instance
    public ReportData captureProduct()
    {
        String code, name, category = "",supplier, warranty;
        double price;
        int stockLevel, option;

        System.out.println("CAPTURE A NEW PRODUCT");
        System.out.println("*************************");
        
        System.out.print("Enter the product code: ");
        code = insert.nextLine();

        System.out.print("Enter the product name: ");
        name = insert.nextLine();

        do
        {
            System.out.println("Select the product category:");
            System.out.println("Desktop Computer - 1");
            System.out.println("Laptop - 2");
            System.out.println("Tablet - 3");
            System.out.println("Printer - 4");
            System.out.println("Gaming Console - 5");
            System.out.print("\nProduct Category >> ");
            option = insert.nextInt();
        } while (option < 1 || option > 5);

        if (option == 1)
        {
            category = "Desktop Computer";
        }
        else if (option == 2)
        {
            category = "Laptop";
        }
        else if (option == 3)
        {
            category = "Tablet";
        }
        else if (option == 4)
        {
            category = "Printer";
        }
        else if (option == 5)
        {
            category = "Gaming Console";
        }
        insert.nextLine(); // Clears the  buffer also

        System.out.print("Indicate the product warranty. Enter (1) for 6 months or any other key for 2 years. ");
        warranty = insert.nextLine();
        if (warranty.equals("1"))
        {
            warranty = "6 months";
        }
        else
        {
            warranty = "2 years";
        }

        System.out.print("Enter the price for " + name + " >> ");
        price = insert.nextDouble();

        System.out.print("Enter the stock level for " + name + " >> ");
        stockLevel = insert.nextInt();

        insert.nextLine(); // Clears the buffer too

        System.out.print("Enter the supplier for " + name + " >> ");
        supplier = insert.nextLine();

        return new ReportData(code, name, category, supplier, warranty, price, stockLevel);
    }

    // Searches for a product in list by code
    public ReportData searchProduct(String productCode)
    {
        if (products.size() == 0) 
        {
            System.out.println("The product cannot be located. Invalid Product");
            return null;
        }

        for (int i = 0; i < products.size(); i++)
        {
            if (products.get(i).getCode().equals(productCode))
            {
                return products.get(i);
            }
        }

        System.out.println("The product cannot be located. Invalid Product");
        return null;
    }

    // Displays details of a matched product
    public void displayProduct(String productCode)
    {
        ReportData foundProduct = searchProduct(productCode);
        if (foundProduct == null) 
        {
            return;
        }

        System.out.println("*******************************************************");
        System.out.println("PRODUCT SEARCH RESULTS");
        System.out.println("*******************************************************");
        System.out.println("PRODUCT CODE:         " + foundProduct.getCode());
        System.out.println("PRODUCT NAME:         " + foundProduct.getName());
        System.out.println("PRODUCT WARRANTY:     " + foundProduct.getWarranty());
        System.out.println("PRODUCT CATEGORY:     " + foundProduct.getCategory());
        System.out.println("PRODUCT PRICE:        " + foundProduct.getPrice());
        System.out.println("PRODUCT STOCK LEVEL:  " + foundProduct.getStockLevel());
        System.out.println("PRODUCT SUPPLIER:     " + foundProduct.getStockLevel()); 
        System.out.println("*******************************************************");
    }

    // Updates warranty, price, or stock level using entered code variable
    public void updateProduct(String productCode)
    {
        String warranty, opt;
        double price;
        int stockLevel;

        ReportData productUpdate = searchProduct(productCode);
        if (productUpdate == null) 
        {
            return;
        }

        System.out.print("Update the warranty? (y) Yes, (n) No ");
        opt = insert.nextLine().toUpperCase();
        if (opt.equals("Y"))
        {
            System.out.print("Indicate the new product warranty. Enter (1) for 6 months or any other key for 2 years. ");
            warranty = insert.nextLine();
            if (warranty.equals("1")) 
            {
                productUpdate.setWarranty("6 months");
            }
            else 
            {
                productUpdate.setWarranty("2 years");
            }
        }
            
        System.out.print("Update the product price? (y) Yes, (n) No ");
        opt = insert.nextLine().toUpperCase();
        if (opt.equals("Y"))
        {
            System.out.print("Enter the new price for " + productUpdate.getName() + " >> ");
            price = insert.nextDouble();
            insert.nextLine();
            productUpdate.setPrice(price);
        }

        System.out.print("Update the stock level? (y) Yes, (n) No ");
        opt = insert.nextLine().toUpperCase();
        if (opt.equals("Y"))
        {
            System.out.print("Enter the new stock level for " + productUpdate.getName() + " >> ");
            stockLevel = insert.nextInt();
            insert.nextLine();
            productUpdate.setStockLevel(stockLevel);
        }

        System.out.println("Product details has been updated successfully!!!");
    }

    // Removes product from list if found
    public void deleteProduct(String productCode)
    {
        ReportData delProduct = searchProduct(productCode);
        if (delProduct == null) 
        {
            return;
        }
        System.out.print("Confirm (Y) yes or (N) no ");
        String confirm = insert.nextLine().toUpperCase();
        if (confirm.equals("Y")) 
        {
            products.remove(delProduct);
            System.out.println("The product is removed successfully!!!");
        }
        else
        {
            System.out.println("Product is still available");
        }
    }

    // Prints full report for all stored items
    public void displayReport()
    {
        if (products.size() < 1)
        {
            System.out.println("Products are not found");
            return; 
        }
        int productNumber = 0;
        int productSum = products.size();
        double productSumValue = 0;
        double average;

        System.out.println("PRODUCT REPORT");
        System.out.println("=============================================================");

        for (int i = 0; i < products.size(); i++)
        {
            productNumber = productNumber + 1;
            System.out.println("PRODUCT " + productNumber);
            System.out.println("-------------------------------------------------------------");
            System.out.println("PRODUCT CODE>>         " + products.get(i).getCode());
            System.out.println("PRODUCT NAME>>         " + products.get(i).getName());
            System.out.println("PRODUCT WARRANTY>>     " + products.get(i).getWarranty());
            System.out.println("PRODUCT CATEGORY>>     " + products.get(i).getCategory());
            System.out.println("PRODUCT PRICE>>        " + products.get(i).getPrice());
            System.out.println("PRODUCT STOCK LEVEL>>  " + products.get(i).getStockLevel());
            System.out.println("PRODUCT SUPPLIER>>     " + products.get(i).getSupplier());
            System.out.println("-------------------------------------------------------------");

            productSumValue += (products.get(i).getPrice() * products.get(i).getStockLevel());
        }

        average = productSumValue / productSum;
        System.out.println("=============================================================");
        System.out.println("TOTAL PRODUCT COUNT: " + productSum);
        System.out.println("TOTAL PRODUCT VALUE: " + productSumValue);
        System.out.println("AVERAGE PRODUCT VALUE: " + average);
    }

    // Evaluates whether user wants to continue. Returns 1 for true, 0 for false
    public int exitApplication()
    {
        System.out.print("Enter (1) to launch menu or any key to exit ");
        String opt = insert.nextLine();
        if (opt.equals("1"))
        {
            return 1;
        }
        else
        {
            return 0;
        }
    }
}