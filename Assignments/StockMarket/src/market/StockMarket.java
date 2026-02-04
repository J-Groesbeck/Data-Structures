package market;

import java.util.ArrayList;
import edu.rutgers.cs112.LL.LLNode;

/**
 * The StockMarket simulates a single user's stock trading activities over a
 * period of time.
 * It manages stock data, user portfolio, transaction history, and account
 * balance.
 *
 * Linked Lists are used for transaction history and portfolio holdings, while
 * an array
 * is used for stock data.
 *
 * @author Vishal Saravanan
 * @author George Janulis
 * @author Sadhana Vasanthakumar
 */
public class StockMarket {

    private Stock[] stockData; // All stock data for the market
    private LLNode<Holding> portfolio; // User's current stock holdings
    private LLNode<Transaction> transactions; // History of all transactions

    private double balance;
    private int currentDay;
    private int transactionCount;
    private int numHoldings;

    /**
     * Constructs a new StockMarket instance with the specified initial balance.
     * Initializes all data structures to null and sets default values for tracking
     * variables.
     *
     * @param initialBalance the starting balance for trading operations
     */
    public StockMarket(double initialBalance) {
        this.stockData = null;
        this.portfolio = null;
        this.transactions = null;
        this.balance = initialBalance;
        this.currentDay = 0;
        this.transactionCount = 0;
        this.numHoldings = 0;
    }

    /**
     * Creates and initializes the stock data array from a CSV input file.
     * Parses the file to extract stock symbols and their historical price data,
     * creating Stock objects for each symbol with complete price history.
     * 
     * The first row contains a single integer, the number of unique stocks.
     * Each subsequent row contains the symbol for a single stock, followed by its
     * price history.
     *
     * @param inputFile the path to the CSV file containing stock data.
     */
    public void readStockData(String inputFile) {
        // WRITE YOUR CODE HERE
        StdIn.setFile(inputFile);
        int size = Integer.parseInt(StdIn.readLine()); // read first line which just lists the length
        stockData = new Stock[size];
        int stockIndex = 0;
        for (int i = 0; i < size; i++) { // loop over each line
            String[] data = StdIn.readLine().split(",");
            double[] prices = new double[data.length - 1];
            for (int j = 1; j < data.length; j++) {
                prices[j - 1] = Double.parseDouble(data[j]);
            }
            stockData[stockIndex] = new Stock(data[0], prices);
            stockIndex++;
        }
    }

    /**
     * Advances the simulation to the next day.
     * Increment currentDay by 1.
     * Then check if currentDay is less than the length of the price history of ANY
     * stock.
     * (all stocks should have the same price history length)
     *
     * @return true if currentDay is less than the stock price history length
     */
    public boolean nextDay() {
        // WRITE YOUR CODE HERE
        currentDay++;
        if (currentDay < stockData[0].getPriceHistory().length) {
            return true;
        }
        return false;
    }

    /**
     * Updates the account balance based on a transaction.
     * Decreases balance for buy transactions and increases for sell transactions.
     *
     * @param qty           the quantity of stocks involved in the transaction
     * @param pricePerShare the price per share at the time of transaction
     * @param type          the transaction type (Transaction.BUY decreases balance,
     *                      Transaction.SELL increases balance)
     */
    public void updateBalance(int quantity, double pricePerShare, String type) {
        // WRITE YOUR CODE HERE
        double totalValue = quantity * pricePerShare;
        if ("BUY".equals(type)) {
            balance -= totalValue;
        } else if ("SELL".equals(type)) {
            balance += totalValue;
        }
    }

    /**
     * Executes a buy transaction for the specified stock and quantity.
     * Attempts to buy the stock if it exists and sufficient funds are available.
     * 
     * View the assignment description for exact implementation details.
     *
     * @param stockID the unique identifier of the stock to purchase
     * @param qty     the quantity of shares to buy
     * @return true if transaction successful, false otherwise
     */
    public boolean buyStock(String stockID, int qty) {
        // WRITE YOUR CODE HERE
        if (qty <= 0) {
            return false;
        }

        Stock buying = null;
        for (int i = 0; i < stockData.length; i++) {
            if (stockID.equals(stockData[i].getStockID())) {
                buying = stockData[i];
                break;
            }
        }
        if (buying == null) {
            return false;
        }

        double pricePerStock = buying.getPriceHistory()[currentDay];
        double totalPrice = qty * pricePerStock;
        if (balance < totalPrice) {
            return false;
        }

        Holding h = new Holding(getNextHoldingID(), buying, qty, totalPrice, currentDay);
        LLNode<Holding> holdingNode = new LLNode<Holding>(h);
        holdingNode.setNext(portfolio);
        portfolio = holdingNode;
        numHoldings++;

        updateBalance(qty, pricePerStock, "BUY");
        addTransaction(h, qty, currentDay, Transaction.BUY);
        return true;
    }

    /**
     * Executes a sell transaction for the specified stock and quantity.
     * Attempts to sell the stock if a holding for it exists. May have to search
     * through and sell
     * multiple holdings to reach the desired quantity, and if so, should sell the
     * highest value holdings first (ignoring their cost).
     * 
     * View the assignment description for exact implementation details.
     *
     * @param stockID the unique identifier of the stock to sell
     * @param qty     the quantity of shares to sell
     * @return true if transaction successful, false otherwise
     */
    public boolean sellStock(String stockID, int qty) {
        // WRITE YOUR CODE HERE
        if (qty <= 0) {
            return false;
        }

        double highestValue = 0;
        LLNode<Holding> prevNode = null;
        LLNode<Holding> prev = null;
        LLNode<Holding> sellingNode = null;
        for (LLNode<Holding> current = portfolio; current != null; current = current.getNext()) {
            if (stockID.equals(current.getData().getStock().getStockID())) {
                double value = current.getData().getQuantity()
                        * current.getData().getStock().getPriceHistory()[currentDay];
                if (value > highestValue) {
                    highestValue = value;
                    sellingNode = current;
                    prevNode = prev;
                }
            }
            prev = current;
        }
        if (sellingNode == null) {
            return false;
        }

        Holding selling = sellingNode.getData();

        if (selling.getQuantity() > qty) {
            selling.setQuantity(selling.getQuantity() - qty);
            updateBalance(qty, selling.getStock().getPriceHistory()[currentDay], "SELL");
            addTransaction(selling, qty, currentDay, Transaction.SELL);
        } else {
            updateBalance(selling.getQuantity(), selling.getStock().getPriceHistory()[currentDay], "SELL");
            addTransaction(selling, selling.getQuantity(), currentDay, Transaction.SELL);

            if (sellingNode == portfolio) {
                portfolio = sellingNode.getNext();
            } else if (prevNode != null) {
                prevNode.setNext(sellingNode.getNext());
            }

            qty -= selling.getQuantity();
            if (qty > 0) {
                sellStock(stockID, qty);
            }
        }
        return true;
    }

    /**
     * Adds a new transaction to the transaction history linked list.
     * Creates a Transaction object with the provided details and adds it to the
     * front
     * of the transaction history list. Automatically assigns a unique transaction
     * ID.
     *
     * @param s              the Stock object involved in the transaction
     * @param transactionDay the day when the transaction occurred
     * @param type           the type of transaction, Transaction.BUY or
     *                       Transaction.SELL
     */
    public void addTransaction(Holding s, int quantity, int transactionDay, String type) {
        // WRITE YOUR CODE HERE
        double pricePerStock = s.getStock().getPriceHistory()[transactionDay];
        Transaction t = new Transaction(transactionCount, transactionDay, s.getStock(), quantity, pricePerStock,
                quantity * pricePerStock, type);
        LLNode<Transaction> transactionNode = new LLNode<Transaction>(t);
        transactionNode.setNext(transactions);
        transactions = transactionNode;
        transactionCount++;
    }

    /**
     * Calculates the Return on Investment (ROI) for a specific stock in the
     * portfolio.
     * ROI is calculated as ((currentValue - totalCost) / totalCost) * 100.
     *
     * @param stockID the unique identifier of the stock to calculate ROI for
     * @return the ROI as a percentage (positive for gains, negative for losses),
     *         or 0.0 if the stock is not found or original price is zero
     */
    public double calculateROI(String stockID) {
        // WRITE YOUR CODE HERE
        double totalCost = 0;
        double totalCurrValue = 0;
        for (LLNode<Holding> current = portfolio; current != null; current = current.getNext()) {
            if (stockID.equals(current.getData().getStock().getStockID())) {
                totalCost += current.getData().getCost();
                totalCurrValue += current.getData().getStock().getPriceHistory()[currentDay]
                        * current.getData().getQuantity();
            }
        }
        if (totalCost == 0) {
            return 0;
        }
        return ((totalCurrValue - totalCost) / totalCost) * 100.0;
    }

    /**
     * Iterates through all portfolio holdings to determine which stocks represent
     * the maximum and minimum total profit values.
     *
     * @return a string array containing the two stock IDs for the extremas.
     */
    public String[] findExtrema() {
        // WRITE YOUR CODE HERE
        if (portfolio != null) {
            LLNode<Holding> highestNode = portfolio;
            LLNode<Holding> lowestNode = portfolio;
            double highestProfit = highestNode.getData().getQuantity() * highestNode.getData().getStock().getPriceHistory()[currentDay] - highestNode.getData().getCost();
            double lowestProfit = highestProfit;
            for (LLNode<Holding> current = portfolio.getNext(); current != null; current = current.getNext()) {
                double profit = current.getData().getQuantity() * current.getData().getStock().getPriceHistory()[currentDay] - current.getData().getCost();
                if (profit > highestProfit) {
                    highestProfit = profit;
                    highestNode = current;
                } else if(profit < lowestProfit) {
                    lowestProfit = profit;
                    lowestNode = current;
                }
            }
            return new String[] {highestNode.getData().getStock().getStockID(), lowestNode.getData().getStock().getStockID()};
        }
        return new String[] { "", "" };
    }

    // Getter Methods
    public Stock[] getStockData() {
        return stockData;
    }

    public LLNode<Holding> getPortfolio() {
        return portfolio;
    }

    public LLNode<Transaction> getTransactions() {
        return transactions;
    }

    public double getBalance() {
        return balance;
    }

    public int getCurrentDay() {
        return currentDay;
    }

    public int getTransactionCount() {
        return transactionCount;
    }

    public int getHoldings() {
        return numHoldings;
    }

    public int getNextHoldingID() {
        LLNode<Transaction> current = transactions;
        int ID = 1;
        while (current != null) {
            if (current.getData().getType() == Transaction.BUY) {
                ID++;
            }
            current = current.getNext();
        }
        return ID;
    }
}