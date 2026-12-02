public class MarketRunner {
    public static void main(String[] args){
        PriceFeed feed = new PriceFeed("AAPL");
        MarketMonitor monitor = new MarketMonitor();
        int count=0;

        try{
            while(count!=50){
                double price=feed.fetchPrice();
                monitor.processTick(price);
                System.out.println(monitor);
                Thread.sleep(5000);
                count++;

            }
       }catch(Exception e){

       }
    }
    
}