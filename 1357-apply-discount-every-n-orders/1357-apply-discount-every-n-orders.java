class Cashier {
int n;
int discount;
Map<Integer,Integer>map=new HashMap<>();
int i=1;
    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n=n;
        this.discount=discount;
        for(int j=0;j<products.length;j++){
            map.put(products[j],prices[j]);
        }
    }
    
    public double getBill(int[] product, int[] amount) {
        double bill=0;
        for(int j=0;j<product.length;j++){
            bill+=map.get(product[j])*amount[j];
        }
        if(i%n==0){
            i++;
            return (bill*(100-discount))/100;
        }
        i++;
       
        return bill;
    }
}

/**
 * Your Cashier object will be instantiated and called as such:
 * Cashier obj = new Cashier(n, discount, products, prices);
 * double param_1 = obj.getBill(product,amount);
 */