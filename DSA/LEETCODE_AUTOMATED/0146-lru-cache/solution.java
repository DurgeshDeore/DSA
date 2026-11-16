class LRUCache {
    int cap;
    LinkedList<Integer> queue;
    HashMap<Integer, Integer> map;

    public LRUCache(int capacity) {
        cap = capacity;
        queue = new LinkedList<>();
        map = new HashMap<>();
    }
    
    public int get(int key) {
        if(!map.containsKey(key)) 
            return -1;
        queue.remove((Integer)key);
        queue.addFirst(key);
        return map.get(key);
    }
    
    public void put(int key, int value) {
        if(map.containsKey(key)){
            queue.remove((Integer)key);
            queue.addFirst(key);
            map.put(key, value);
            return;
        }
        if(queue.size() == cap){ // exceeds cap
            int nLru = queue.remove(cap-1);
            map.remove(nLru);
        }
        
        queue.addFirst(key);
        map.put(key, value);
    }
}

/**
 * Your LRUCache object will be instantiated and called as such:
 * LRUCache obj = new LRUCache(capacity);
 * int param_1 = obj.get(key);
 * obj.put(key,value);
 */
