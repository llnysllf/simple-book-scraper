package com.scraper.book_scraper_app;

public class Book {
    private String title;
    private double price;
    private String stockStatus;

    public Book(String title, double price, String stockStatus){
        this.title = title;
        this.price = price;
        this.stockStatus = stockStatus;
    }

    public String getTitle() {
        return title;
    }

    public double getPrice() {
        return price;
    }

    public String getStockStatus() {
        return stockStatus;
    }

    @Override
    public String toString(){
        return "Title: " + title + " | Price: £" + price + " | Status: " + stockStatus;
    }
}
