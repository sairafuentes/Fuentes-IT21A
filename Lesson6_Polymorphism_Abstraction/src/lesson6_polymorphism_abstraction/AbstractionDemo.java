
package lesson6_polymorphism_abstraction;

abstract class Instrument {

    // Abstract
    public abstract void play();

    // Concrete
    public void tune() {
        System.out.println("The instrument is ready to play.");
    }
}

class Guitar extends Instrument {

    @Override
    public void play() {
        System.out.println("Playing guitar by strumming the strings.");
    }
}

class Piano extends Instrument {

    @Override
    public void play() {
        System.out.println("Playing piano by pressing the keys.");
    }
}
public class AbstractionDemo {
  
     public static void main(String[] args) {

        Instrument instrument1 = new Guitar();
        Instrument instrument2 = new Piano();

        instrument1.play();
        instrument1.tune();

        instrument2.play();
        instrument2.tune();
    }
}

