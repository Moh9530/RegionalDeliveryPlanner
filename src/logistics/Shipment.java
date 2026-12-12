package logistics;

public class Shipment {

    private String shipmentId;
    private double weightKg;
    private int urgency;
    private String origin;
    private String destination;

    public Shipment(String shipmentId, double weightKg,
                    int urgency, String origin, String destination) {

        setShipmentId(shipmentId);
        setWeightKg(weightKg);
        setUrgency(urgency);
        setOrigin(origin);
        setDestination(destination);
    }

    public String getShipmentId() {
        return shipmentId;
    }

    public double getWeightKg() {
        return weightKg;
    }

    public int getUrgency() {
        return urgency;
    }

    public String getOrigin() {
        return origin;
    }

    public String getDestination() {
        return destination;
    }

    public void setShipmentId(String shipmentId) {
        if (shipmentId == null || shipmentId.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid shipment ID");
        }
        this.shipmentId = shipmentId;
    }

    public void setWeightKg(double weightKg) {
        if (weightKg <= 0 || !Double.isFinite(weightKg)) {
            throw new IllegalArgumentException("Weight must be positive");
        }
        this.weightKg = weightKg;
    }

    public void setUrgency(int urgency) {
        if (urgency < 1 || urgency > 3) {
            throw new IllegalArgumentException(
                    "Urgency must be 1, 2, or 3"
            );
        }
        this.urgency = urgency;
    }

    public void setOrigin(String origin) {
        if (origin == null || origin.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid origin");
        }
        this.origin = origin;
    }

    public void setDestination(String destination) {
        if (destination == null || destination.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid destination");
        }
        this.destination = destination;
    }

    @Override
    public String toString() {
        return "Shipment {" +
                "ID='" + shipmentId + '\'' +
                ", Weight=" + weightKg + " kg" +
                ", Urgency=" + urgency +
                ", Origin='" + origin + '\'' +
                ", Destination='" + destination + '\'' +
                '}';
    }
}
