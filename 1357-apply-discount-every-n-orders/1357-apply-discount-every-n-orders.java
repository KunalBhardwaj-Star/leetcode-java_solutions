class Cashier {
    int discount;
    int n;
    int count;
    HashMap<Integer , Double> amountMap;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.discount = discount;
        this.n = n;
        this.count = 0;
        this.amountMap = new HashMap<>();

        for(int i = 0 ; i < products.length ; i++){
            amountMap.put(products[i] , (double)prices[i]); // mapping product's id with there respective price values
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        int len = product.length;
        double pricing = 0;

        for(int i = 0 ; i < len ; i++){
            pricing += (double)amount[i] * amountMap.get(product[i]);
        }

        count++;

        if(count == n) {
            pricing *= (100.0 - discount) / 100.0;
            count = 0;
        }

        return pricing;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */