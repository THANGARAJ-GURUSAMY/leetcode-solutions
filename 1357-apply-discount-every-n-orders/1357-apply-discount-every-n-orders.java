
class Cashier {
    HashMap<Integer, Integer> map = new HashMap<>();
    int n;
    int discount;
    int count = 0;

    public Cashier(int n, int discount, int[] products, int[] prices) {
        this.n = n;
        this.discount = discount;

        for(int i = 0; i < products.length; i++) {
            map.put(products[i], prices[i]);
        }
    }

    public double getBill(int[] product, int[] amount) {
        double sum = 0;

        count++;

        for(int i = 0; i < product.length; i++) {
            sum += map.get(product[i]) * amount[i];
        }

        if(count % n == 0) {
            sum = sum * (100 - discount) / 100.0;
        }

        return sum;
    }
}
