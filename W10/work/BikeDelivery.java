package W10.work;

public class BikeDelivery extends DeliveryPerson {
    private double fuelAllowance;

    BikeDelivery(int id, String name, double basePayment, double fuelAllowance) {
        super(id, name, basePayment);
        this.fuelAllowance = fuelAllowance;
    }

    @Override
    public double calculatePayment() {
        return super.calculatePayment() + fuelAllowance;
    }

    public double calculatePayment(int extraOrders) {
        return calculatePayment() + (extraOrders * 100);
    }

    @Override
    public String toString() {
        return super.toString() + "\n" + " Vehicle: Bike" +"\n"+ "Payment: " + calculatePayment();
    }
}