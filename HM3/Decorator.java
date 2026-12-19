public class Decorator {
    interface Coffee {
        String getDescription();
        int getCost();
    }

    static class Espresso implements Coffee {
        public String getDescription() { return "Espresso"; }
        public int getCost() { return 100; }
    }

    abstract static class CoffeeDecorator implements Coffee {
        protected final Coffee coffee;

        protected CoffeeDecorator(Coffee coffee) {
            this.coffee = coffee;
        }
    }

    static class MilkDecorator extends CoffeeDecorator {
        public MilkDecorator(Coffee coffee) { super(coffee); }
        public String getDescription() { return coffee.getDescription() + ", milk"; }
        public int getCost() { return coffee.getCost() + 30; }
    }

    static class SugarDecorator extends CoffeeDecorator {
        public SugarDecorator(Coffee coffee) { super(coffee); }
        public String getDescription() { return coffee.getDescription() + ", sugar"; }
        public int getCost() { return coffee.getCost() + 10; }
    }

    public static void main(String[] args) {
        Coffee espresso = new Espresso();
        Coffee coffee = new SugarDecorator(new MilkDecorator(espresso));
        System.out.println(espresso.getDescription() + ": " + espresso.getCost());
        System.out.println(coffee.getDescription() + ": " + coffee.getCost());
    }
}
