public class ExitGate {
    private PaymentProvider provider;

    public ExitGate(String gateNumber, ParkingSystemManager manager) {
        super(gateNumber, manager);
    }

    public String getGateNumber() {
        return gateNumber;
    }

    public String getParkingManager() {
        return manager;
    }
}