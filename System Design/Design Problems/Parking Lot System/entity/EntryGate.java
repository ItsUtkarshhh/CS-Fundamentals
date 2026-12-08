public class EntryGate {
    public EntryGate(String gateNumber, ParkingSystemManager manager) {
        super(gateNumber, manager);
    }

    public String getGateNumber() {
        return gateNumber;
    }

    public String getParkingManager() {
        return manager;
    }
}