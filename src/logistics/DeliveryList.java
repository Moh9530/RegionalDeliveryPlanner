
package logistics;

public class DeliveryList {

    private static class Node {
        Shipment data;
        Node next;

        Node(Shipment data) {
            this.data = data;
            this.next = null;
        }
    }

    private Node head;
    private Node tail;
    private int size = 0;

    // Add shipment while preserving urgency order
    public void addStop(Shipment shipment) {
        addUrgentStop(shipment);
    }

    // Insert shipment according to urgency priority
    public void addUrgentStop(Shipment shipment) {

        if (shipment == null) {
            throw new IllegalArgumentException("Shipment cannot be null");
        }

        if (containsShipment(shipment.getShipmentId())) {
            throw new IllegalArgumentException(
                    "Shipment ID already exists."
            );
        }

        Node newNode = new Node(shipment);

        if (head == null) {
            head = newNode;
            tail = newNode;
            size++;
            return;
        }

        if (shipment.getUrgency() < head.data.getUrgency()) {
            newNode.next = head;
            head = newNode;
            size++;
            return;
        }

        Node current = head;

        while (current.next != null &&
                current.next.data.getUrgency() <= shipment.getUrgency()) {
            current = current.next;
        }

        newNode.next = current.next;
        current.next = newNode;

        if (newNode.next == null) {
            tail = newNode;
        }

        size++;
    }

    // Remove shipment using its ID
    public boolean removeStop(String shipmentId) {

        if (shipmentId == null || shipmentId.trim().isEmpty()) {
            return false;
        }

        shipmentId = shipmentId.trim();

        if (head == null) {
            return false;
        }

        if (head.data.getShipmentId().equals(shipmentId)) {
            head = head.next;
            size--;

            if (head == null) {
                tail = null;
            }

            return true;
        }

        Node current = head;

        while (current.next != null &&
                !current.next.data.getShipmentId().equals(shipmentId)) {
            current = current.next;
        }

        if (current.next == null) {
            return false;
        }

        if (current.next == tail) {
            tail = current;
        }

        current.next = current.next.next;
        size--;

        return true;
    }

    // Display all shipments
    public void displayStops() {

        if (head == null) {
            System.out.println("The delivery list is empty.");
            return;
        }

        Node current = head;

        while (current != null) {
            System.out.println(current.data);
            current = current.next;
        }
    }

    public boolean containsShipment(String shipmentId) {

        if (shipmentId == null || shipmentId.trim().isEmpty()) {
            return false;
        }

        Node current = head;

        while (current != null) {

            if (current.data.getShipmentId().equals(shipmentId)) {
                return true;
            }

            current = current.next;
        }

        return false;
    }

    // Return number of shipments
    public int getSize() {
        return size;
    }
}


