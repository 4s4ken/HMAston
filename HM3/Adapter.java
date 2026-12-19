public class Adapter {
    static class LegacyPrinter {
        public void printOld() {
            System.out.println("Printing with legacy printer");
        }
    }

    interface ModernPrinter {
        void printNew();
    }

    static class PrinterAdapter implements ModernPrinter {
        private final LegacyPrinter printer;

        public PrinterAdapter(LegacyPrinter printer) {
            this.printer = printer;
        }

        public void printNew() {
            printer.printOld();
        }
    }

    public static void main(String[] args) {
        ModernPrinter printer = new PrinterAdapter(new LegacyPrinter());
        printer.printNew();
    }
}
