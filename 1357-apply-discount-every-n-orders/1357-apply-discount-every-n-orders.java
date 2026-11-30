class Cashier {
    int n;
    int discount;
    Map<Integer, Integer> map = new HashMap<>();
    int num = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;
        for(int i=0; i<products.length; i++){
            map.put(products[i], prices[i]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        num++;
        if(num%n == 0){
            double discountAmount = (double)discount/100;
            return billing(product, amount)*(1-discountAmount);
        }
        return billing(product, amount);
    }
    public double billing(int[] product, int[] amount) {
        double subTotal = 0;
        int size = product.length;
        for(int i=0; i<size; i++){
            subTotal += amount[i]*map.get(product[i]);
        }
        return subTotal;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */