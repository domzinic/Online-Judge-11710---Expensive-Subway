
// Expensive Subway problem (P2-part A)
// Startup code given in the Fall 2025 for csi2110/csi2510
// This file only contains basic commands to read the data from the input files.
// Use and modify it freely
// 
// Do not forget to add your name and student number on each program file you submit
//
// Dominic Petrut 300422463
import java.util.*;
import java.util.Scanner;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.Objects;




class Main {

    public static void main (String[] args) {


      Scanner scanner = new Scanner(System.in); // Note that for Online Judge the input must be given in the standard I/O
            // to read from input files use the command 'java Main < test1.txt', test1.txt should be in the same folder
                                

      int nv, ne; 


      while (true) { // This loop repeats for each problem that is included in the same input file (until 0 0 is read)

      	nv=scanner.nextInt(); // read number of vertices
      	ne=scanner.nextInt(); // read number of edges
        // System.out.println(nv +" " + ne);
        if ((nv==0) && (ne==0)) {
            scanner.close();
            return; // if both are zero it is indication to stop 
        }
        

        ArrayList<String> vertexNames=new ArrayList<String>(); // reading vertex names into an Array List
      	for (int v=0; v<nv; v++) {
          String vName = scanner.next(); // here a vertex name is read
          vertexNames.add(vName);  
          // System.out.println(vName);
      	}

        Graph<String> g = new Graph<>();
        Map<String, Vertex<String>> map = new HashMap<>();

        // Create each vertex ONCE
        for (String name : vertexNames) {
          Vertex<String> v = new Vertex<>(name);
          g.insertVertex(v);
          map.put(name, v);
        }
        // you should do something here to add the vertices to the graph

      	for (int e=0; e<ne; e++) {
          String v1Name = scanner.next(); // a vertex name that is one end of the edge
          String v2Name = scanner.next(); // a vertex name that is the other end of the edge
          int weight=scanner.nextInt(); // edge weight is given
          // System.out.println(v1Name+" "+v2Name+" "+weight);
          // here you have a new edge information: {v1Name,v2Name} with weight 'weight'
          // you should do something here in order to add this edge to the graph
          
          
      
          
          
          Vertex<String> v1 = map.get(v1Name);
          Vertex<String> v2 = map.get(v2Name);
          
          g.insertEdge(v1,v2,weight);
      	} 

       String home=scanner.next(); // here is the name of the vertex of Peter's home
        // System.out.println(home);


        Kruskal<String> krus = new Kruskal<>();
        KeWrapper<String> j = krus.KruskalMST(g);
        ArrayList<KEdge<String>> edges = j.getList();

        // if num of clusters isnt one
        if (j.getNumOfClusters() != 1){
          System.out.println("Impossible");
          
        } else {
          int sum = 0;
          for (KEdge<String> e : edges){
            sum += e.getVal();
          }
          System.out.println(sum);
        }
        


        

        // Below is a silly printout that no matter the input give the answer "Impossible"
        // You should substitute this to call your algorithms/methods that will produce the correct answer         



      }
      
    

   }

}
class KEdge<E> implements Comparable<KEdge<E>> {


  //private Edge<E> e1;
  //private Edge<E> e2;
  private Vertex<E> v1;
  private Vertex<E> v2;
  private int val;
  //private Cluster<E> clus;
 // private Node<E> node;

  public KEdge(Vertex<E> v1, Vertex<E> v2, int val){
      this.v1 = v1;
      this.v2 = v2;
      this.val = val;
      //this.node = new Node<>(null);
      //this.clus = new Cluster<>(node);
      
      //clus = new Cluster();
  }
 
  public Vertex<E> getV1(){
      return v1;
  }
  public Vertex<E> getV2(){
      return v2;
  }
  public int getVal(){
      return val;
  }
  //public Cluster<E> getCluster(){
  //    return clus;
  //}
  //public Node<E> getNode(){
  //    return node;
  //}

  
  //@Override
  public int compareTo(KEdge<E> other){
      //if (val < other.val){return -1;}
      //if (val == other.val){return 0;}
      //return 1;
      return Integer.compare(val,other.val);
  }


}


class Graph<E>{
    private Map<Vertex<E>,ArrayList<Edge<E>>> adjMap; 
    private ArrayList<KEdge<E>> kEdges;
    private ArrayList<Vertex<E>> vertList;

    public Graph(){
    
        adjMap = new HashMap<>();
        kEdges = new ArrayList<>();
        vertList = new ArrayList<>();
    }

    public void insertVertex(Vertex<E> v){
        // putIfAbsent to avoid adding an already existing edge
        adjMap.putIfAbsent(v, new ArrayList<>());
        // if this causes problems fix
        if (!vertList.contains(v)){
            vertList.add(v);
        }
    }
    public void insertEdge(Vertex<E> v1, Vertex<E> v2, int val){
        // in case the edge already exists. We want a simple graph here.
        //if (areAdjacent(v1,v2)){return;}

        // add verticies if not already there
        // note: addVertex wont add a second copy if already there.
        insertVertex(v1);
        insertVertex(v2);
        adjMap.get(v1).add(new Edge<E>(v2, val));
        adjMap.get(v2).add(new Edge<E>(v1, val));

        // add the K-Edge
        kEdges.add(new KEdge<>(v1,v2,val));

    }
    public void removeEdge(Vertex<E> v1,Vertex<E> v2){
        // remove edge but keep vertices
        ArrayList<Edge<E>> v1lst = adjMap.get(v1);
        ArrayList<Edge<E>> v2lst = adjMap.get(v2);

        // iterate through lists to remove the edge from each
        if (v1lst != null) {
            Iterator<Edge<E>> iterator = v1lst.iterator();
            while (iterator.hasNext()){
                Edge<E> e = iterator.next();
                if (e.getOther().equals(v2)){
                    iterator.remove();
                }
            }
        }
        if (v2lst != null) {
            Iterator<Edge<E>> iterator = v2lst.iterator();
            while (iterator.hasNext()){
                Edge<E> e = iterator.next();
                if (e.getOther().equals(v1)){
                    iterator.remove();
                }
            }
        }

        Iterator<KEdge<E>> kIt = kEdges.iterator();
            while (kIt.hasNext()){
                KEdge<E> e = kIt.next();
                Vertex<E> vertex1 = e.getV1();
                Vertex<E> vertex2 = e.getV2();
                if ((vertex1.equals(v1)&&vertex2.equals(v2)) || (vertex1.equals(v2)&&vertex2.equals(v1))){
                    kIt.remove(); // note: remove might cause slowness, consider linkedlist. 
                    // i dont think there is much removing involved anyways so it shouldnt matter for the assignent.
                    return; // cut out of loop early
                }
            }
        

    }
    // make sure E is from (from) and to something else
    public void removeEdge(Vertex<E> from, Edge<E> e){
        removeEdge(from, e.getOther());
    }
    
    public ArrayList<Edge<E>> incidentEdges(Vertex<E> v){
        // note: returns regular edges, not K-edges
        ArrayList<Edge<E>> out = adjMap.get(v);
        if (out != null){
            return out;
        } else {
            // return empty list instead of null (to avoid calling stuff on null later)
            return new ArrayList<>();
        }
    }
    

    public boolean areAdjacent(Vertex<E> v1, Vertex<E> v2){
        // note: hash map makes this possibly O(n). No big O requirments, but if code runs slow, consider changing
        // the way that the "adjacency list" is implemented (class model perhaps.)
        // hopefully shouldnt matter as HashMap is average O(1) as seen in class (Maybe modify hash function / change vertex hashcode?)

        // two ways to implement this, either just go through v1, then go through the list, or get each list, compare size and go through smallest.
        // i will go with the second as it should be faster assuming that the hash lookup is O(1). Consider changing if code is slow.

        ArrayList<Edge<E>> v1lst = adjMap.get(v1);
        ArrayList<Edge<E>> v2lst = adjMap.get(v2);

        // make sure lists arent null. Shouldnt happen null list is never put into the map but you never know.
        if (v1lst == null || v2lst == null){return false;}

        if (v1lst.size() <= v2lst.size()){ 
            // v1lst size is smallest
            for (Edge<E> e : v1lst){
                if (e.getOther().equals(v2)){return true;}
            }
            return false;
        } else {
            // v2lst is the smallest
            for (Edge<E> e : v2lst){
                if (e.getOther().equals(v1)){return true;}
            }
            return false;
        }

        // once again, a positional list could possibly make runtime faster. Consider switching if code is slow.

    }

    // perhaps not necessary??
    public void removeVertex(Vertex<E> v){
        
        if(!adjMap.containsKey(v)){return;}
        else {
            ArrayList<Edge<E>> vlist = adjMap.get(v);
            ArrayList<Vertex<E>> vlist_other = new ArrayList<>();

            for (Edge<E> e : vlist){
                vlist_other.add(e.getOther());
            }

            // removeEdge handles both directions.
            for (Vertex<E> v2 : vlist_other){
                removeEdge(v,v2);
            }

            adjMap.remove(v);
            vertList.remove(v);
        }
    }

    public ArrayList<KEdge<E>> getKEdges(){
        return kEdges;

    }
    public ArrayList<Vertex<E>> getVertices(){
        return vertList;
    }

}
class Cluster<E> {
  private int size;
  private Node<E> leader;
  private int index;
  private Position<Cluster<E>> pos;
  private int lakeSz;

  public Cluster(Node<E> leader){
      this.leader = leader;
      this.size = 1;
      lakeSz = 0;
      leader.setCluster(this);
  }
  // getters
  public Node<E> getLeader(){
      return leader;
  }
  public int getSize(){
      return size;
  }
  public int getIndex(){
      return index;
  }
  public Position<Cluster<E>> getPosition(){
      return pos;
  }
  // setters
  public void setLeader(Node<E> newLeader){
      this.leader = newLeader;
  }
  public void setSize(int s){
      this.size = s;
  }
  public void incrementSize(int k){
      this.size += k;
  }
  public void setIndex(int k){
      this.index = k;
  }
  public void setPosition(Position<Cluster<E>> p){
      this.pos = p;
  }

  // lake methods
  public void setLakeSize(int k){
      lakeSz = k;
  }
  public int getLakeSz(){
      return lakeSz;
  }
  public void addLakeSize(int k){
      lakeSz += k;
  }



}
class Node<E> implements Position<E>{

  // instance variables
  private E element;
  private Node<E> next;
  //private Node<E> leader;
  private Cluster<E> cluster;

  // constructor
  public Node(E elem){
      this.element = elem;
      this.next = null;
      this.cluster = null;
      //this.leader = this;
  }

  // getters
  public E getElement(){
      return element;
  }
  //public Node<E> getLeader(){
  //    return this.leader;
  //
  public Node<E> getNext(){
      return this.next;
  }
  public Cluster<E> getCluster(){
      return this.cluster;
  }

  // setters
  public void setElem(E elem){
      this.element = elem;
  }
  public void setNext(Node<E> next){
      this.next = next;
  }
  public void setCluster(Cluster<E> cluster){
      this.cluster = cluster;
  }
  //public void setLeader(Node<E> leader){
  //    this.leader = leader;
  //}

}
class Edge<E> {


  // we only hold other vertex since adjacency map holds the original vertex.
  private Vertex<E> other;
  private int val;

  public Edge(Vertex<E> other, int val){
      this.other = other;
      this.val = val;
  }

  public Vertex<E> getOther(){
      return other;
  }
  public int getValue(){
      return val;
  }
  
}
class KeWrapper<E> {
  private ArrayList<KEdge<E>> list;
  private int numOfClusters;

  public KeWrapper(ArrayList<KEdge<E>> arr, int con){
      this.list = arr;
      this.numOfClusters = con;
  }
  public ArrayList<KEdge<E>> getList(){
      return list;
  }
  public int getNumOfClusters(){
      return numOfClusters;
  }
}
class Partition<E> {

    private LinkedPositionalList<Cluster<E>> clusterLst;
    private int numOfClusters;
    // O(1)
    
    public Partition(){
        numOfClusters = 0;
        clusterLst = new LinkedPositionalList<Cluster<E>>();
    }
    
    public Node<E> makeCluster(E x){
        Node<E> node = new Node<E>(x);
        Cluster<E> cluster = new Cluster<E>(node);
        node.setCluster(cluster);

        // give the cluster its position in the list so we have instant access later on!
        Position<Cluster<E>> p = clusterLst.addLast(cluster);
        cluster.setPosition(p);
        numOfClusters++;
        return node;
    }
    // O(1)
    public Node<E> find(Node<E> p){
        return p.getCluster().getLeader();
    }
    //
    public void union(Node<E> p, Node<E> q){
        Cluster<E> c1 = p.getCluster();
        Cluster<E> c2 = q.getCluster();

        if (c1 == c2){  // same cluster
            return;
        }
        // we merge the smaller cluster into the larger one so we do less operations.
        // we merge the end of smaller cluster to the start of larger one due to the singly linked nature of the nodes.
        // so the leader becomes the smaller cluster's leader.
        if (c1.getSize() < c2.getSize()){
            merge(c1,c2);
            clusterLst.remove(c1.getPosition());
        } else {
            merge(c2,c1);
            clusterLst.remove(c2.getPosition());
        }
    }

    private void merge(Cluster<E> smaller, Cluster<E> larger){

        //to make O(min(c1,c2)), we put smaller one into the larger one, i.e
        // c1 into c2. then set the last .next of smaller to the first of larger
        // so we have one complete chain.
        
        // iterate through smaller
        Node<E> iterator = smaller.getLeader();
        // set the smaller nodes' cluster to larger
        while (iterator.getNext() != null){
            iterator.setCluster(larger);
            iterator = iterator.getNext();
        }
        // last set
        iterator.setCluster(larger);
        iterator.setNext(larger.getLeader());
        larger.incrementSize(smaller.getSize());
        larger.setLeader(smaller.getLeader());
        numOfClusters--;
    }

    public E element(Node<E> p){
        return p.getElement();
    }
    public int numberOfClusters(){
        return numOfClusters;
    }
    public int clusterSize(Node<E> p){
        return (p.getCluster().getSize());

    }
    public ArrayList<Node<E>> clusterPositions(Node<E> p){
        Node<E> temp = p.getCluster().getLeader();
        ArrayList<Node<E>> array = new ArrayList<Node<E>>(p.getCluster().getSize());
        while (temp != null) {
            array.add(temp);
            temp = temp.getNext();
        }
        return array;
    }
    /*
    public ArrayList<Integer> clusterSizes() {
        if (clusterLst.size() == 0){
            return new ArrayList<Integer>();
        }
        Position<Cluster<E>> p = clusterLst.first();
        ArrayList<Integer> out = new ArrayList<Integer>(clusterLst.size());
        while (clusterLst.after(p) != null){
            out.add(p.getElement().getSize()+p.getElement().getLakeSz());
            p = clusterLst.after(p);
        }
        // because we didnt add the last one yet to avoid exception
        out.add(p.getElement().getSize()+p.getElement().getLakeSz());
        out.sort(Collections.reverseOrder());
        return out;
    }*/
    
    

    public ArrayList<Cluster<E>> getClusterList(){
        ArrayList<Cluster<E>> out = new ArrayList<>(clusterLst.size());
        Position<Cluster<E>> tmp = clusterLst.first();
        while (tmp != null){
            out.add(tmp.getElement());
            tmp = clusterLst.after(tmp);
        }
        return out;
    }


}

class Kruskal<E> {


    //private Partition<E> partition;

    public KeWrapper<E> KruskalMST(Graph<E> g){
        ArrayList<Vertex<E>> vertices = g.getVertices();
        //int i = 0;
        Partition<E> partition = new Partition<>();
        for (Vertex<E> v : vertices){
            Node<E> node = partition.makeCluster(v.getValue());
            v.setNode(node);
            //v.setNode(new Node<E>(v.getValue()));
            //v.setCluster(new Cluster<>(v.getNode()));
        }
        PriorityQueue<KEdge<E>> q = new PriorityQueue<>();
        ArrayList<KEdge<E>> edges = g.getKEdges();
        for (KEdge<E> e : edges){
            q.add(e);
        }

        ArrayList<KEdge<E>> t = new ArrayList<KEdge<E>>();
        while (!q.isEmpty()){
            //in order of edges low to high
            KEdge<E> cur = q.remove();
            Vertex<E> v1 = cur.getV1();
            Vertex<E> v2 = cur.getV2();
            // if cluster is not the same, add that edge and union
            if (partition.find(v1.getNode()) != partition.find(v2.getNode())){
                t.add(cur);
                partition.union(v1.getNode(),v2.getNode());
            }
        }
        

        return new KeWrapper<>(t, partition.numberOfClusters());

        

    }


}
class Vertex<E> {
    // stored data in vertex
    private E val;
    private Node<E> node;
    private Cluster<E> cluster;
    // constructor
    public Vertex(E val){
        this.val = val;
        //node = new Node<>(val);
    }

    // getters & setters
    public void setValue(E val){
        this.val = val;
    }
    public E getValue(){
        return this.val;
    }
    public void setCluster(Cluster<E> x){
        this.cluster = x;
    }
    public Node<E> getNode(){
        return node;
    }
    public void setNode(Node<E> n){
        this.node = n;
    }
    public Cluster<E> getCluster(){
        return cluster;
    }
    

    // overrides (for comparisions)
    @Override
    public boolean equals(Object o){
        if (this == o){return true;}
        if (!(o instanceof Vertex)){return false;}
        Vertex<?> v = (Vertex<?>) o;
        return this.val.equals(v.val);
    }
    // Maybe not necessary, remove later if possible.
    @Override
    public int hashCode(){
        // so hash is determined on value, not the vertex object
        return Objects.hash(this.val);
    }



}
interface Position<E> {
  E getElement() throws IllegalStateException;
}
interface PositionalList<E> {
  int size();
  boolean isEmpty();
  Position<E> first();
  Position<E> last();
  Position<E> before(Position<E> p) throws IllegalArgumentException;
  Position<E> after(Position<E> p) throws IllegalArgumentException;
  Position<E> addFirst(E e);
  Position<E> addLast(E e);
  Position<E> addBefore(Position<E> p, E e) throws IllegalArgumentException;
  Position<E> addAfter(Position<E> p, E e) throws IllegalArgumentException;
  E set(Position<E> p, E e) throws IllegalArgumentException;
  E remove(Position<E> p) throws IllegalArgumentException;

}
class LinkedPositionalList<E> implements PositionalList<E> {

  private static class Node<E> implements Position<E> {
      private E element;
      private Node<E> prev;
      private Node<E> next;
      public Node(E e, Node<E> p, Node<E> n){
          element = e;
          prev = p;
          next = n;
      }
      public E getElement() throws IllegalStateException {
          if (next == null){
              throw new IllegalStateException("Position is no longer valid");
          }
          return element;
      }
      public Node<E> getPrev(){
          return prev;
      }
      public Node<E> getNext() {
          return next;
      }
      public void setElement(E e){
          element = e;
      }
      public void setPrev(Node<E> p){
          prev = p;
      }
      public void setNext(Node<E> n){
          next = n;
      }
  }
  // end of nested node class

// instance variables of the linkedpositionallist
private Node<E> header;
private Node<E> trailer;
private int size = 0;

public LinkedPositionalList(){
  // note i added E in the <> fix if it causes issues
  header = new Node<>(null,null,null);
  trailer = new Node<>(null, header, null);
  header.setNext(trailer);
}

// private utilities
// validates the position and returns it as a node

private Node<E> validate(Position<E> p) throws IllegalArgumentException {
  if (!(p instanceof Node)) {
      throw new IllegalArgumentException("Invalid p");
  }
  Node<E> node = (Node<E>) p; // safe cast
  if (node.getNext( ) == null){ // convention for defunct node
      throw new IllegalArgumentException("p is no longer in the list");
  }
  return node;
  }

// returns the given node as a position (or null if it is a sentinel)
private Position<E> position(Node<E> node){
  if (node == header || node == trailer){
      return null; // do not expose user to the sentinels???
  }
  return node;
}

// public accessor methods
// returns number of elements in the linke dlist
public int size() {return size;}

// tests wether the linked list is empty
public boolean isEmpty() {return size == 0;}

// returns the first position in the linked list (or null, if empty)
public Position<E> first() {
  return position(header.getNext());
}

// returns the last position in the linked list, or null if empty
public Position<E> last() {
  return position(trailer.getPrev());
}

// returns the position immediately before posiution p 
public Position<E> before(Position<E> p) throws IllegalArgumentException {
  Node<E> node = validate(p);
  return position(node.getPrev());
}

// returns the position immediately after posiution p 
public Position<E> after(Position<E> p) throws IllegalArgumentException {
  Node<E> node = validate(p);
  return position(node.getNext());
}

//  private utilities
// adds elemenbt e to the linked list between the given nodes
private Position<E> addBetween(E e, Node<E> pred, Node<E> succ){
  Node<E> newest = new Node<>(e, pred, succ); // create and link a new node
  pred.setNext(newest);
  succ.setPrev(newest);
  size++;
  return newest;
}

// public update methods
// inserts elemebnt e at the front of the linked list and resturns its new position
public Position<E> addFirst(E e){
  return addBetween(e, header, header.getNext());
}

// inserts elemebnt e at the back of the linked list abd ....
public Position<E> addLast(E e){
  return addBetween(e, trailer.getPrev(), trailer);
}
// inserts element e immediately before position p
public Position<E> addBefore(Position<E> p, E e) throws IllegalArgumentException {
  Node<E> node = validate(p);
  return addBetween(e, node.getPrev(), node);
}

// inserts element e immediately after posiution p
public Position<E> addAfter(Position<E> p, E e) throws IllegalArgumentException {
  Node<E> node = validate(p);
  return addBetween(e, node, node.getNext());
}

// replaces the element stored at position p and return the replaced element
public E set(Position<E> p, E e) throws IllegalArgumentException {
  Node<E> node = validate(p);
  E answer = node.getElement();
  node.setElement(e);
  return answer;
}
// removes the element stored at p and retursn it
public E remove(Position<E> p) throws IllegalArgumentException {
  Node<E> node = validate(p);
  Node<E> predecessor = node.getPrev();
  Node<E> successor = node.getNext();
  predecessor.setNext(successor);
  successor.setPrev(predecessor);
  size--;
  E answer = node.getElement();
  node.setElement(null);
  node.setNext(null);
  node.setPrev(null);
  return answer;
}

}




