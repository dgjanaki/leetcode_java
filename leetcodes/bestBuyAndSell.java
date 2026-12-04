public class bestBuyAndSell {
    public static void main(String[] args) {
        int[] arr = {7,1,5,3,6,4};
        System.out.println(SellBuy(arr));

    }


    static int SellBuy(int[] arr) {
        int min = arr[0];
        int maxProfit = 0;

        for (int i = 0; i < arr.length; i++) {
            int currentPrice = arr[i];

            if (currentPrice < min) {
                min = currentPrice;
            }

            int profit = currentPrice - min;

            if (profit > maxProfit) {
                maxProfit = profit;
            }
        }

        return maxProfit;
    }
}



        
    

