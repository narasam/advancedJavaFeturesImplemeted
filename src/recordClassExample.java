public class recordClassExample {

    // java 17 feature Record class isused just to store data
    // all the data members are private and final, its immutable class
    // record class can not extends other class, record class extends record class only
    // tostring equals method are ready with parameterized constructor
    // can not create instance variable, you will have to define as constructor parameter

    record Alien(int id, String name) { }

    public static void main(String args[]) {

        Alien a1 = new Alien(1,"Nandita");
        Alien a2 = new Alien(2,"Rasam");

        System.out.println(a1.equals(a2));
        System.out.println(a1);


    }
}
