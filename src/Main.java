import managers.*;
import models.*;

import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        StockManager stockManager = new StockManager();
        TradingEngine tradingEngine = new TradingEngine();
        PortfolioManager portfolioManager = new PortfolioManager();
        TransactionHistory transactionHistory = new TransactionHistory();
        MarketAnalytics marketAnalytics = new MarketAnalytics();
        RiskManager riskManager = new RiskManager();

        while (true) {

            System.out.println("\\n===== ALGOTRADE MENU =====");

            System.out.println("1. Add Stock");
            System.out.println("2. View Stocks");
            System.out.println("3. Buy Stock");
            System.out.println("4. Process Orders");
            System.out.println("5. View Portfolio");
            System.out.println("6. View Transactions");
            System.out.println("7. Market Analytics");
            System.out.println("8. Risk Analysis");
            System.out.println("9. Exit");

            System.out.print("Enter Choice: ");

            int choice = sc.nextInt();

            switch (choice) {

                case 1:

                    Stock stock = new Stock(
                            1,
                            "TCS",
                            3500,
                            1000,
                            500000
                    );

                    stockManager.addStock(stock);

                    break;

                case 2:

                    stockManager.displayStocks();

                    break;

                case 3:

                    Order order = new Order(
                            101,
                            "TCS",
                            10,
                            "BUY",
                            3500
                    );

                    tradingEngine.placeOrder(order);

                    Transaction transaction = new Transaction(
                            1001,
                            "TCS",
                            10,
                            35000
                    );

                    transactionHistory.addTransaction(transaction);

                    portfolioManager.addToPortfolio(
                            new Stock(
                                    1,
                                    "TCS",
                                    3500,
                                    10,
                                    500000
                            )
                    );

                    break;

                case 4:

                    tradingEngine.processOrders();

                    break;

                case 5:

                    portfolioManager.viewPortfolio();

                    break;

                case 6:

                    transactionHistory.displayTransactions();

                    break;

                case 7:

                    marketAnalytics.analyzeMarket();

                    break;

                case 8:

                    riskManager.analyzeRisk();

                    break;

                case 9:

                    System.exit(0);

                default:

                    System.out.println("Invalid Choice");
            }
        }
    }
}