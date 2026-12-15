interface Printable {
    void print();
}

interface Scannable {
    void scan();
}

class MultiFunctionPrinter implements Printable, Scannable {
    public void print() {
        System.out.println("Multi-function printer is printing.");
    }

    public void scan() {
        System.out.println("Multi-function printer is scanning.");
    }
}

class BasicPrinter implements Printable {
    public void print() {
        System.out.println("Basic printer is printing.");
    }
}

public class MultipleInheritanceInterfaces {
    public static void main(String[] args) {
        MultiFunctionPrinter multi = new MultiFunctionPrinter();
        BasicPrinter basic = new BasicPrinter();

        multi.print();
        multi.scan();
        basic.print();
    }
}
