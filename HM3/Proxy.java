public class Proxy {
    interface Database {
        void read();
    }

    static class RealDatabase implements Database {
        public void read() {
            System.out.println("Reading database");
        }
    }

    static class ProxyDatabase implements Database {
        private final Database database;
        private final boolean authorized;

        public ProxyDatabase(Database database, boolean authorized) {
            this.database = database;
            this.authorized = authorized;
        }

        public void read() {
            System.out.println("Checking access rights...");
            if (authorized) {
                database.read();
            } else {
                System.out.println("Access denied");
            }
        }
    }

    public static void main(String[] args) {
        Database database = new RealDatabase();
        new ProxyDatabase(database, true).read();
        new ProxyDatabase(database, false).read();
    }
}
