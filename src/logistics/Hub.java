package logistics;

public class Hub {

    private String hubId;
    private String name;
    private String location;

    public Hub(String hubId, String name, String location) {
        setHubId(hubId);
        setName(name);
        setLocation(location);
    }

    public String getHubId() {
        return hubId;
    }

    public String getName() {
        return name;
    }

    public String getLocation() {
        return location;
    }

    public void setHubId(String hubId) {
        if (hubId == null || hubId.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid Hub ID");
        }
        this.hubId = hubId.trim();
    }

    public void setName(String name) {
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid Hub name");
        }
        this.name = name.trim();
    }

    public void setLocation(String location) {
        if (location == null || location.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid location");
        }
        this.location = location.trim();
    }

    @Override
    public String toString() {
        return "Hub {" +
                "ID='" + hubId + '\'' +
                ", Name='" + name + '\'' +
                ", Location='" + location + '\'' +
                '}';
    }
}
