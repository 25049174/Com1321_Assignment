
//ReportData class is a blueprint of the objects that will be created
public class ReportData
{
    private String code;
    private String name;
    private String category;
    private String supplier;
    private String warranty;
    private double price;
    private int stockLevel;

    // Constructor to initialize object fields
    public ReportData(String code, String name, String category, String supplier, String warranty, double price, int stockLevel)
    {
        this.code = code;
        this.name = name;
        this.category = category;
        this.supplier = supplier;
        this.warranty = warranty;
        this.price = price;
        this.stockLevel = stockLevel;
    }

    // Setters
    public void setWarranty(String newWarranty)
    {
        warranty = newWarranty;
    }

    public void setPrice(double newPrice)
    {
        price = newPrice;
    }

    public void setStockLevel(int newStockLevel)
    {
        stockLevel = newStockLevel;
    }

    // Getters
    public String getCode()
    {
        return code;
    }

    public String getName()
    {
        return name;
    }

    public String getCategory()
    {
        return category;
    }

    public String getSupplier()
    {
        return supplier;
    }

    public String getWarranty()
    {
        return warranty;
    }

    public double getPrice()
    {
        return price;
    }

    public int getStockLevel()
    {
        return stockLevel;
    }

}