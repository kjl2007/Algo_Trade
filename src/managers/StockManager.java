package managers;

import models.Stock;

import java.util.ArrayList;

public class StockManager {

    private ArrayList<Stock> stocks = new ArrayList<>();

    public void addStock(Stock stock) {

        stocks.add(stock);

        System.out.println("Stock Added Successfully");
    }

    public void displayStocks() {

        if (stocks.isEmpty()) {
            System.out.println("No Stocks Available");
            return;
        }

        for (Stock stock : stocks) {
            System.out.println(stock);
        }
    }

    public Stock searchStock(String symbol) {

        for (Stock stock : stocks) {

            if (stock.getSymbol().equalsIgnoreCase(symbol)) {
                return stock;
            }
        }

        return null;
    }
}