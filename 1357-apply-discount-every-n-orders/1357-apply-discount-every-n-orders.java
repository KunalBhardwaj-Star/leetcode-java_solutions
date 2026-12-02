class Cashier {

    int n;
    int discount;
    int count;
    HashMap<Integer , Double> mapAmountId;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        this.count = 0;
        this.mapAmountId = new HashMap<>();

        for(int i = 0 ; i < products.length ; i++){
            mapAmountId.put(products[i] , (double)prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double price = 0;

        for(int i = 0 ; i < product.length ; i++){
            price += (double)amount[i] * mapAmountId.get(product[i]);
        }

        count++;

        if(count == n){
            count = 0;
            price *= (100.0 - discount) / 100.0;
        }

        return price;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */