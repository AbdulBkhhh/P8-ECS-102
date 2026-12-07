// Reflection Questions:
// You found the highest, lowest, and average price of a stream that never ends, without an array. Explain how that is possible. - It's possible to find these prices without an array by updating a running total, tick counter, and by comparing each new price to the current highest and lowest prices as they come in.
// A classmate initializes lowestPrice = 0 in the constructor and has no first-tick case. What will their program print for Low, and why? - Their program will print 0 for Low because the first price will not be compared to any previous price, and lowestPrice will remain 0 until a price lower than 0 is encountered.
// What happens if you forget to read the next line at the bottom of the loop in MonitorRunner? - The program will enter an infinite loop, continuously processing the same tick.
// Why are currentPrice, highestPrice, and the others instance variables instead of local variables inside processTick? - They must be instance variables so their values can stay unchanged across multiple calls to processTick.
// Could you find the median price this way, with only tracking variables? Why or why not? - No. To find the median, you need to have access to the middle elements of the dataset, which cant be determined from running total values or extreme values.


public class MarketMonitor {
private double currentPrice;
private double tickChange;
private double lowestPrice;
private double highestPrice;
private int totalTicks;
private double priceSum;
public MarketMonitor(){
    totalTicks=0;
    currentPrice=0;
    tickChange=0; 
    highestPrice=0; 
    lowestPrice=0; 
    priceSum=0;

}

public double getCurrentPrice(){
    return currentPrice;
}

public double getHighestPrice(){
    return highestPrice;
}

public double getLowestPrice(){
    return lowestPrice;
}

public int getTotalTicks(){
    return totalTicks;
}


public double getAveragePrice(){
    if(totalTicks == 0){
        return 0;
    }
    return priceSum/totalTicks;
}

 public void processTick(double price){
    if (totalTicks == 0){
        tickChange = 0;
    }
     else {
        tickChange = price - currentPrice;
     }

     currentPrice = price;
     totalTicks++;
     priceSum += currentPrice;

     if(totalTicks == 1){
        highestPrice = currentPrice;
        lowestPrice = currentPrice;
     }else if(currentPrice > highestPrice){
        highestPrice = currentPrice;
     }else if(currentPrice < lowestPrice){
        lowestPrice = currentPrice;
     }

     }

    
    public String toString()
    {
        return String.format("Tick %d | Price: $%,.2f (%+.2f) | High: $%,.2f | Low: $%,.2f | Avg: $%,.2f",
                totalTicks, currentPrice, tickChange, highestPrice, lowestPrice, getAveragePrice());
    }
}