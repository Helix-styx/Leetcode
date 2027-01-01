class Node {
    int key;
    int val;
    int freq;
    Node prev;
    Node next;

    Node(int key, int val){
        this.key = key;
        this.val = val;
        this.freq = 1;
    }
}

class DoublyLinkedList {

    Node head;
    Node tail;
    int size;

    DoublyLinkedList(){
        head = new Node(-1,-1);
        tail = new Node(-1,-1);

        head.next = tail;
        tail.prev = head;
        size = 0;
    }

    public void delete(Node node){
        node.next.prev = node.prev;
        node.prev.next = node.next;
        size--;
    }

    public void insert(Node node){
        tail.prev.next = node;
        node.prev = tail.prev;
        node.next = tail;
        tail.prev = node;
        size++;
    }
}

class LFUCache {

    HashMap<Integer, DoublyLinkedList> freqmap;
    HashMap<Integer, Node> m;
    int size;
    int minFreq;

    public void updateList(Node node){
        int oldfreq = node.freq;
        DoublyLinkedList dll = freqmap.get(node.freq);
        dll.delete(node);
        if(dll.size==0){
            freqmap.remove(node.freq);
            
            if(oldfreq==minFreq) minFreq++;
        } 
        dll = freqmap.computeIfAbsent(++node.freq, k -> new DoublyLinkedList());
        dll.insert(node);
    }

    public LFUCache(int capacity) {
        freqmap = new HashMap<>();
        m = new HashMap<>();
        size = capacity;
        minFreq = 0;
    }
    
    public int get(int key) {
        if(m.containsKey(key)){
            Node node = m.get(key);
            updateList(node);
            return node.val;
        }else return -1;
    }
    
    public void put(int key, int value) {
        if(m.containsKey(key)){
            Node node = m.get(key);
            node.val=value;
            updateList(node);
        }else{
            if(m.size()==size){
                DoublyLinkedList dll = freqmap.get(minFreq);
                Node node = dll.head.next;
                dll.delete(node);
                m.remove(node.key);
            }
            Node node = new Node(key,value);
            minFreq = 1;
            DoublyLinkedList dll = freqmap.computeIfAbsent(
                1, k -> new DoublyLinkedList()
            );
            dll.insert(node);
            m.put(key, node);
        }
    }
}