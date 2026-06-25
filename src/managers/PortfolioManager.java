package managers;

import models.Portfolio;
import models.Stock;

public class PortfolioManager {

    private Portfolio portfolio = new Portfolio();

    public void addToPortfolio(Stock stock) {

        portfolio.addStock(stock);

        System.out.println("Stock Added To Portfolio");
    }

    public void viewPortfolio() {
        portfolio.displayPortfolio();
    }
}