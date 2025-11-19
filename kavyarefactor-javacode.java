public class Main {
    public double calculateTotal(double price, int qty) {
        return price * qty;}
    public static void main(String[] args) {
        Main m = new Main();
        System.out.println(m.calculateTotal(10,2));
    }
  
}
