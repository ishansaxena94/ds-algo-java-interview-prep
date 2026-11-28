package arrays;

public class StockBuyAndSellSingleTxn {

	static void maximizeProfit(int[] arr) {

		if (arr == null || arr.length == 0) {
			return;
		}

		int maxProfit = 0;
		int maxima, minima;

		int i = 0;
		while (i < arr.length) {

			while (i+1 < arr.length && arr[i+1] < arr[i]) {
				i++;
			}
			minima = arr[i];

			while ((i+1 < arr.length) && arr[i] < arr[i+1] ) {
				i++;
			}
			maxima = arr[i];

			maxProfit = Math.max(maxProfit, maxima - minima);
			i++;
		}

		System.out.println("Maximum possible profit is " + maxProfit);

	}

	static void maximizeProfitV2(int[] arr) {

	}

	public static void main(String[] args) {
		int[] prices = { 100, 180, 260, 310, 40, 535, 695 };
		maximizeProfit(prices);

		prices = new int[]{ 7, 10, 6, 5, 4, 2, 1 };
		maximizeProfit(prices);

		prices = new int[]{ 7, 6, 5, 4, 3, 2, 1 };
		maximizeProfit(prices);

		prices = new int[]{ 5, 5, 5, 5, 5 };
		maximizeProfit(prices);
	}
}
