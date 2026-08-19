// when you want to restrict inheritance go for sealed classes in software design
//example, payment gateway only interested with two other gateway to use its inheritance
// permitted class has to be either sealed/no-sealed/final
//final class can not inherited further
// sub classes can be non-sealed which can be exted by other classes



sealed class A extends Thread implements Cloneable permits B, C {

}

non-sealed class B extends A {

}

final class C extends A {

}

class D {

}

// similary its for interface, permitted interface has to be either sealed or non-sealed,
// interface can not be final hence only two options

sealed interface X permits Y {

}
non-sealed interface  Y extends X {

}

public class SealedClassExample {

    public static void main(String args[]) {


    }
}
