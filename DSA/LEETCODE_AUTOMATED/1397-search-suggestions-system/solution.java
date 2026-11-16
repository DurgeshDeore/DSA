class Solution {
    public List<List<String>> suggestedProducts(String[] products, String searchWord) {
        List<List<String>> res = new ArrayList<>();
        HashMap<String, ArrayList<String>> map = new HashMap<>();
        Arrays.sort(products);

        for(String product: products){
            int m = product.length();
            for(int i=1; i<=m; i++){
                String key = product.substring(0, i);
                map.putIfAbsent(key, new ArrayList<>());
                if(map.get(key).size() < 3) map.get(key).add(product);
            }
        }
        int n = searchWord.length();
        for(int i=1; i<=n; i++){
            String key = searchWord.substring(0, i);
            res.add(map.getOrDefault(key, new ArrayList<>()));
        }
        return res;
    }
}
