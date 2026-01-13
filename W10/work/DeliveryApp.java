package W10.work;

public class DeliveryApp {
    public static void main(String[] args) {
        BikeDelivery bike = new BikeDelivery(1, "yujit", 8000, 1500);
        CarDelivery car = new CarDelivery(2, "yuish", 10000, 3000);

        System.out.println(bike);
        System.out.println("Bike Payment with Extra Orders: " + bike.calculatePayment(5));

        System.out.println(car);
        System.out.println("Car Payment with Extra Orders: " + car.calculatePayment(3));
    }
}