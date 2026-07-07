import java.util.HashMap;
import java.util.Map;

public class LRUCache {

    class Node{
        int key;
        int val;
        Node prev,next;

        Node(int key, int val){
            this.key = key;
            this.val = val;
        }
    }

    private int capacity;
    private Map<Integer, Node> map;
    private Node head,  tail;

    LRUCache(int capacity){
        this.capacity = capacity;
        map = new HashMap<>();

        head = new Node(0,0);
        tail = new Node(0,0);
        head.next = tail;
        tail.prev = head;
    }

    //remove node form list
    void remove(Node node){
        node.prev.next = node.next;
        node.next.prev = node.prev;
    }

    // insert node into list
    void insert(Node node){
        node.next = head.next;
        node.prev = head;


        head.next.prev = node;
        head.next = node;

    }

    // get
    int get(int key){
        if(!map.containsKey(key)){
            return -1;
        }

        Node node = map.get(key);

        //lru cache
        remove(node);
        insert(node);

        return node.val;
    }

    //put
    void put(int key, int val){

        if(map.containsKey(key)){
            Node node = map.get(key);
            node.val = val;

            remove(node);
            insert(node);
        }
        else{
            if(capacity==map.size()){
                Node lru = tail.prev;
                remove(lru);
                map.remove(lru.key);
            }
            else{
                Node newNode = new Node(key,val);
                insert(newNode);
                map.put(key, newNode);
            }
        }



    }


}
