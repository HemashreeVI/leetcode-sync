class Cashier {
    int n;
    int discount;
    int[] priceList;
    int count = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;

        priceList = new int[201];

        for (int i = 0; i < products.length; i++) {
            priceList[products[i]] = prices[i];
        }
    }

    public double getBill(int[] product, int[] amount) {
        count++;

        double bill = 0;

        for (int i = 0; i < product.length; i++) {
            bill += priceList[product[i]] * amount[i];
        }

        if (count % n == 0) {
            bill = bill * (100 - discount) / 100.0;
        }

        return bill;
    }
}