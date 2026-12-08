public abstract class BuildingGate {
    private String gateNumber;
    private ParkingSystemManager manager;

    public BuildingGate(String gateNumber, ParkingSystemManager manager) {
        this.gateNumber = getNumber;
        this.manager = manager;
    }

    public String getGateNumber() {
        return gateNumber;
    }

    public String getParkingManager() {
        return manager;
    }
}