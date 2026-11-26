public class Main {
    static void main(String[] args) {
        Phone nokia = new Phone("Nokia");
        Phone samsung = new Phone("Samsung","S25pro");
        Phone iPhone = new Phone("iPhone","18 pro max",1299);
        System.out.printf("%-8s %-8s %-12s%n","BRAND","MODEL","PRICE");
        nokia.print();
        samsung.print();
        iPhone.print();

    }

}
