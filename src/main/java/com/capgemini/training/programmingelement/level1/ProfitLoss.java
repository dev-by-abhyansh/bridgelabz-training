package com.capgemini.training.programmingelement.level1;

public class ProfitLoss {
    public static void main(String[] args) {
        double costPrice = 129.0;
        double sellingPrice = 191.0;
        double profit = sellingPrice - costPrice;
        double profitPercentage = (profit / costPrice) * 100.0;
        double loss = costPrice - sellingPrice;
        double lossPercentage = (loss / costPrice) * 100.0;

        if (profit > 0) {
            System.out.println("The Cost Price is INR " + costPrice + " and Selling Price is INR " + sellingPrice
                    + "\nThe Profit is INR " + profit + " and the Profit Percentage is " + profitPercentage + "%");
        } else if (loss > 0) {
            System.out.println("The Cost Price is INR " + costPrice + " and Selling Price is INR " + sellingPrice
                    + "\nThe Loss is INR " + loss + " and the Loss Percentage is " + lossPercentage + "%");
        } else {
            System.out.println("There is no profit and no loss.");
        }
    }
}
