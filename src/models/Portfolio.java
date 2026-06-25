package models;

import java.util.ArrayList;

public class Portfolio {

    private ArrayList<Stock> holdings = new ArrayList<>();

    public void addStock(Stock stock) {
        holdings.add(stock);
    }

    public void displayPortfolio() {

        if (holdings.isEmpty()) {
            System.out.println("Portfolio Empty");
            return;
        }

        for (Stock stock : holdings) {
            System.out.println(stock);
        }
    }
}