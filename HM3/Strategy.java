public class Strategy {
    interface PaymentStrategy {
        void pay();
    }

    static class CardPayment implements PaymentStrategy {
        public void pay() {
            System.out.println("Payment by card");
        }
    }

    static class CashPayment implements PaymentStrategy {
        public void pay() {
            System.out.println("Payment in cash");
        }
    }

    static class OnlineStore {
        private PaymentStrategy strategy;

        public OnlineStore(PaymentStrategy strategy) {
            this.strategy = strategy;
        }

        public void setStrategy(PaymentStrategy strategy) {
            this.strategy = strategy;
        }

        public void checkout() {
            strategy.pay();
        }
    }

    public static void main(String[] args) {
        OnlineStore store = new OnlineStore(new CardPayment());
        store.checkout();
        store.setStrategy(new CashPayment());
        store.checkout();
    }
}
