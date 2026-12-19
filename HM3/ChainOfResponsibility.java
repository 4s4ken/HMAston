public class ChainOfResponsibility {
    abstract static class SupportHandler {
        private SupportHandler nextHandler;

        public SupportHandler setNext(SupportHandler handler) {
            nextHandler = handler;
            return handler;
        }

        public void handle(int level) {
            if (canHandle(level)) {
                process();
            } else if (nextHandler != null) {
                nextHandler.handle(level);
            } else {
                System.out.println("No handler available");
            }
        }

        protected abstract boolean canHandle(int level);
        protected abstract void process();
    }

    static class Operator extends SupportHandler {
        protected boolean canHandle(int level) { return level == 1; }
        protected void process() { System.out.println("Handled by operator"); }
    }

    static class Engineer extends SupportHandler {
        protected boolean canHandle(int level) { return level == 2; }
        protected void process() { System.out.println("Handled by engineer"); }
    }

    static class Director extends SupportHandler {
        protected boolean canHandle(int level) { return level == 3; }
        protected void process() { System.out.println("Handled by director"); }
    }

    public static void main(String[] args) {
        SupportHandler operator = new Operator();
        operator.setNext(new Engineer()).setNext(new Director());
        operator.handle(1);
        operator.handle(2);
        operator.handle(3);
        operator.handle(4);
    }
}
