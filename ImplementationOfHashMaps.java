//it is implemented in the form of array of linked list.
import java.util.*;
public class ImplementationOfHashMaps{
    static class HashMap<K,V>{//generic class
        private class Node{
            K key;
            V value;
             
            public Node(K key,V value){
                this.key=key;
                this.value=value;
            }
        }

        private int n;
        private int N;
        private LinkedList<Node> buckets[];
        @SuppressWarnings("unchecked")
        public HashMap(){
            this.N=4;
            this.buckets=new LinkedList[4];
            for(int i=0;i<4;i++){
                this.buckets[i]=new LinkedList<>();
            }
        }
        private int hashFunction(K key){ //bi - 0 to N-1 ,therefore we use Math.abs(bi)%N 
            int bi=key.hashCode();
            return Math.abs(bi)%N;
        }

        private int searchInLL(int bi,K key){
            LinkedList<Node> ll=buckets[bi];
            for(int i=0;i<ll.size();i++){
                Node node=ll.get(i);
                if(node.key.equals(key)){
                    return i;
                }
            }
            return -1;
        }
        public boolean containsKey(K key){
            int bi=hashFunction(key);
            int di=searchInLL(bi,key);
            if(di==-1){
                return false;
            }
            else{
                return true;
            }
        }
        public V remove(K key){
            int bi=hashFunction(key);
            int di=searchInLL(bi,key);
            if(di==-1){
                return null;
            }
            else{
                Node node=buckets[bi].remove(di);
                n--;
                return node.value;
            }
        }
        public ArrayList<K> keySet(){
            ArrayList<K> keys=new ArrayList<>();
            for(int i=0;i<buckets.length;i++){
                LinkedList<Node> ll=buckets[i];
                for(int j=0;j<ll.size();j++){
                    Node node=ll.get(j);
                    keys.add(node.key);
                }
            }
            return keys;
        }
        public boolean isEmpty(){
            return n==0;
        }
        public V get(K key){
            int bi=hashFunction(key);
            int di=searchInLL(bi,key);
            if(di==-1){
                return null;
            }
            else{
                Node node=buckets[bi].get(di);
                return node.value;
            }
        } 

        private void rehash(){
            LinkedList<Node> oldBuck[]=buckets;
            buckets=new LinkedList[N*2];
            for(int i=0;i<buckets.length;i++){
                buckets[i]=new LinkedList<>();
            }
            for(int i=0;i<oldBuck.length;i++){
                LinkedList<Node> ll=oldBuck[i];
                for(int j=0;j<ll.size();j++){
                    Node node=ll.get(j);
                    put(node.key,node.value);
                }
            }
        }
        public void put(K key,V value){
            int bi=hashFunction(key);
            int di=searchInLL(bi,key);
            if(di==-1){
                buckets[bi].add(new Node(key,value));
                n++;
            }
            else{
                Node data = buckets[bi].get(di);
                data.value = value;
            }
            double lamda=(double)n/N;
            if(lamda>2.0){
                rehash();
            }
        }
    }
    public static void main(String[] args){
        HashMap<String,Integer> map=new HashMap<>();
        map.put("India",100);
        map.put("China",150);
        map.put("US",50);
        map.put("Nepal",10);
        map.put("Bhutan",5);
        ArrayList<String> keys=map.keySet();
        for(int i=0;i<keys.size();i++){
            String key=keys.get(i);
            Integer value=map.get(key);
            System.out.println(key+" "+value);
        }
    }
}
