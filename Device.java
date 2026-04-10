import java.util.UUID;

class Device {
    private String assetId;
    private String deviceType;
    private String hostname;
    private Customer customer;
    private boolean online;

    public Device(String deviceType, String hostname, Customer customer, boolean online) {
        if (deviceType == null || deviceType.isEmpty())
            throw new IllegalArgumentException("deviceType darf nicht leer sein!");
        if (hostname == null || hostname.isEmpty())
            throw new IllegalArgumentException("hostname darf nicht leer sein!");
        if (customer == null)
            throw new IllegalArgumentException("customer darf nicht null sein!");

        this.assetId = UUID.randomUUID().toString(); // automatisch eindeutig chat gpt
        this.deviceType = deviceType;
        this.hostname = hostname;
        this.customer = customer;
        this.online = online;
    }

    public String getAssetId() { return assetId; }
    public String getDeviceType() { return deviceType; }
    public String getHostname() { return hostname; }
    public Customer getCustomer() { return customer; }
    public boolean isOnline() { return online; }
    public void setOnline(boolean online) { this.online = online; }

    @Override
    public String toString() {
        return deviceType + " (" + hostname + ") for " + customer.getCompanyName() +
                " [Online: " + online + "]";
    }
}