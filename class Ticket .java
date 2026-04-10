class Ticket {
    private static int counter = 1; // automatische Ticket-ID
    private int id;
    private String title;
    private String description;
    private String priority;
    private Customer customer;
    private Device device;
    private Admin assignedAdmin;
    private boolean open;

    public Ticket(String title, String description, String priority, Customer customer, Device device) {
        if (title == null || title.isEmpty())
            throw new IllegalArgumentException("Titel darf nicht leer sein!");
        if (description == null || description.isEmpty())
            throw new IllegalArgumentException("Beschreibung darf nicht leer sein!");
        if (customer == null)
            throw new IllegalArgumentException("customer darf nicht null sein!");
        if (device == null)
            throw new IllegalArgumentException("device darf nicht null sein!");

        this.id = counter++;
        this.title = title;
        this.description = description;
        this.priority = priority;
        this.customer = customer;
        this.device = device;
        this.open = true;
        this.assignedAdmin = null;
    }

    public int getId() { return id; }
    public String getTitle() { return title; }
    public String getDescription() { return description; }
    public String getPriority() { return priority; }
    public Customer getCustomer() { return customer; }
    public Device getDevice() { return device; }
    public Admin getAssignedAdmin() { return assignedAdmin; }
    public boolean isOpen() { return open; }

    public void assignAdmin(Admin admin) {
        if (!open)
            throw new IllegalStateException("Ticket ist bereits geschlossen!");
        if (assignedAdmin != null)
            throw new IllegalStateException("Ticket ist bereits zugewiesen!");
        if (!admin.isAvailable())
            throw new IllegalStateException("Admin ist nicht verfügbar!");

        assignedAdmin = admin;
        admin.setAvailable(false);
    }

    public void closeTicket() {
        if (!open) return;
        open = false;
        if (assignedAdmin != null)
            assignedAdmin.setAvailable(true);
    }

    @Override
    public String toString() {
        return "Ticket{" +
                "id=" + id +
                ", title='" + title + '\'' +
                ", description='" + description + '\'' +
                ", priority='" + priority + '\'' +
                ", customer=" + customer +
                ", device=" + device +
                ", assignedAdmin=" + assignedAdmin +
                ", open=" + open +
                '}';
    }
}