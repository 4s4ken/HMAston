public class BuilderDemo {
    static class Pizza {
        private final boolean cheese;
        private final boolean sauce;
        private final boolean mushrooms;

        private Pizza(Builder builder) {
            cheese = builder.cheese;
            sauce = builder.sauce;
            mushrooms = builder.mushrooms;
        }

        public static class Builder {
            private boolean cheese;
            private boolean sauce;
            private boolean mushrooms;

            public Builder addCheese() {
                cheese = true;
                return this;
            }

            public Builder addSauce() {
                sauce = true;
                return this;
            }

            public Builder addMushrooms() {
                mushrooms = true;
                return this;
            }

            public Pizza build() {
                return new Pizza(this);
            }
        }

        @Override
        public String toString() {
            return "Pizza{cheese=" + cheese + ", sauce=" + sauce
                    + ", mushrooms=" + mushrooms + "}";
        }
    }

    public static void main(String[] args) {
        Pizza pizza = new Pizza.Builder().addCheese().addSauce().build();
        System.out.println(pizza);
        System.out.println(new Pizza.Builder().addMushrooms().build());
    }
}
