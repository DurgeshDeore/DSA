class ProductOfNumbers {
    ArrayList<Integer> products;
    public ProductOfNumbers() {
        products = new ArrayList<>();
        products.add(1);
    }
    
    public void add(int num) {
        int n = products.size();
        if(num == 0){
            products = new ArrayList<>();
            products.add(1);
            return;
        }else{
            products.add(products.get(n-1)*num);
        }
    }
    
    public int getProduct(int k) {
        int n = products.size();
        if(n <= k) return 0;
        return products.get(n-1)/products.get(n-k-1);
    }
}

/**
 * Your ProductOfNumbers object will be instantiated and called as such:
 * ProductOfNumbers obj = new ProductOfNumbers();
 * obj.add(num);
 * int param_2 = obj.getProduct(k);
 */
