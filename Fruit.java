package explicite_chain;

public class Fruit {
    
}

class mango extends Fruit{

    
    mango(int a){
        System.out.println("i am soo sweet");

        System.out.println("mango cost for each fruit is :"+a);
    }


    mango(){
        this(20);
        System.out.println("i am mango fruit");
    }

}

class r{
    public static void main(String[] args) {
        mango m = new mango();
    }
}
