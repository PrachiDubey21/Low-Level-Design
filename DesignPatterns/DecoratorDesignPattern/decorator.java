import java.util.*;

// Component Interface
interface Coffee {
    String getDescription();
    int getCost();
}

// Concrete Component
class BasicCoffee implements Coffee {

    @Override
    public String getDescription() {
        return "Basic Coffee";
    }

    @Override
    public int getCost() {
        return 100;
    }
}

// Abstract Decorator
abstract class CoffeeDecorator implements Coffee {

    protected Coffee coffee;

    public CoffeeDecorator(Coffee coffee) {
        this.coffee = coffee;
    }
}

// Concrete Decorator 1
class MilkDecorator extends CoffeeDecorator {

    public MilkDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + " + Milk";
    }

    @Override
    public int getCost() {
        return coffee.getCost() + 20;
    }
}

// Concrete Decorator
class ChocolateDecorator extends CoffeeDecorator {

    public ChocolateDecorator(Coffee coffee) {
        super(coffee);
    }

    @Override
    public String getDescription() {
        return coffee.getDescription() + " + Chocolate";
    }

    @Override
    public int getCost() {
        return coffee.getCost() + 30;
    }
}

public class decorator {

    public static void main(String[] args) {

        Coffee coffee = new BasicCoffee();
        coffee = new MilkDecorator(coffee);
        coffee = new ChocolateDecorator(coffee);

        System.out.println("Coffee: " + coffee.getDescription());
        System.out.println("Total Cost: Rs." + coffee.getCost());

        System.out.println();


        Coffee coffee2 = new BasicCoffee();
        coffee2 = new MilkDecorator(coffee2);

        System.out.println("Coffee: " + coffee2.getDescription());
        System.out.println("Total Cost: Rs." + coffee2.getCost());

    }
}
