package com.example.sales;

public class Sale {

    private int transactionId;
    private String date;
    private String product;
    private String category;
    private double amount;
    private String city;
    private String region;
    private String salesPerson;

    public Sale(int transactionId, String date, String product, String category,
                double amount, String city, String region, String salesPerson) {
        this.transactionId = transactionId;
        this.date = date;
        this.product = product;
        this.category = category;
        this.amount = amount;
        this.city = city;
        this.region = region;
        this.salesPerson = salesPerson;
    }

    public int getTransactionId() {
        return transactionId;
    }

    public String getDate() {
        return date;
    }

    public String getProduct() {
        return product;
    }

    public String getCategory() {
        return category;
    }

    public double getAmount() {
        return amount;
    }

    public String getCity() {
        return city;
    }

    public String getRegion() {
        return region;
    }

    public String getSalesPerson() {
        return salesPerson;
    }

    @Override
    public String toString() {
        return "Sale{" +
                "transactionId=" + transactionId +
                ", date='" + date + '\'' +
                ", product='" + product + '\'' +
                ", category='" + category + '\'' +
                ", amount=" + amount +
                ", city='" + city + '\'' +
                ", region='" + region + '\'' +
                ", salesPerson='" + salesPerson + '\'' +
                '}';
    }

    public static Sale fromCsv(String line) {
        String[] parts = line.split(",");
        int transactionId = Integer.parseInt(parts[0].trim());
        String date = parts[1].trim();
        String product = parts[2].trim();
        String category = parts[3].trim();
        double amount = Double.parseDouble(parts[4].trim());
        String city = parts[5].trim();
        String region = parts[6].trim();
        String salesPerson = parts[7].trim();

        return new Sale(transactionId, date, product, category, amount, city, region, salesPerson);
    }
}
