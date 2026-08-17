package explicite_chain;

public class Vehicle {
    Vehicle(int a){
        System.out.println("i am a vehicle constructor");
        System.out.println("cost of vehicle is : "+a);
    }


}

class car extends Vehicle{

 

    car(){
           super(400000);  // if we don't provide the super construtor by mannual it will thorw error bcz no argument constructor will be created by complier by  defaultr so
        System.out.println("i am car constructor");

    }

}

class A{

    public static void main(String[] args) {
        car c = new car();
    }
}
