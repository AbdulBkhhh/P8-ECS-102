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