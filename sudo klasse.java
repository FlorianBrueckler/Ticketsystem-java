import java.util.ArrayList;
import java.util.List;

class SudoITServiceDesk {

    private List<Customer> customers;
    private List<Device> devices;
    private List<Admin> admins;
    private List<Ticket> tickets;

    public SudoITServiceDesk() {
        customers = new ArrayList<>();
        devices = new ArrayList<>();
        admins = new ArrayList<>();
        tickets = new ArrayList<>();

    }

    public void addCustomer(Customer customer) {
        if (customer == null) {
            System.out.println("Customer is null!");
            return;
        }

        for (Customer c : customers) {
            if (c.getCustomerId().equals(customer.getCustomerId())) {
                System.out.println("Customer ID already exists!");
                return;
            }
        }

        customers.add(customer);
        System.out.println("Customer added: " + customer.getCompanyName());
    }

    public void addDevice(Device device) {
        if (device == null) {
            System.out.println("Device is null!");
            return;
        }

        for (Device d : devices) {
            if (d.getAssetId().equals(device.getAssetId())) {
                System.out.println("Asset ID already exists!");
                return;
            }
        }

        devices.add(device);
        System.out.println("Device added: " + device.getHostname());
    }

    public void addAdmin(Admin admin) {
        if (admin == null) {
            System.out.println("Admin is null!");
            return;
        }

        admins.add(admin);
        System.out.println("Admin added: " + admin.getName());
    }

    public void createTicket(Ticket ticket) {
        if (ticket == null) {
            System.out.println("Ticket is null!");
            return;
        }

        for (Ticket t : tickets) {
            if (t.getId() == ticket.getId()) {
                System.out.println("Ticket ID already exists!");
                return;
            }
        }

        tickets.add(ticket);
        System.out.println("Ticket created: " + ticket.getTitle());
    }

    public void assignTicket(int ticketId, String adminName) {

        Ticket foundTicket = null;
        Admin foundAdmin = null;

        for (Ticket t : tickets) {
            if (t.getId() == ticketId) {
                foundTicket = t;
                break;
            }
        }

        for (Admin a : admins) {
            if (a.getName().equalsIgnoreCase(adminName)) {
                foundAdmin = a;
                break;
            }
        }

        if (foundTicket == null) {
            System.out.println("Ticket not found!");
            return;
        }

        if (foundAdmin == null) {
            System.out.println("Admin not found!");
            return;
        }

        foundTicket.assignAdmin(foundAdmin);
        System.out.println("Ticket assigned!");
    }

    public void closeTicket(int ticketId) {

        for (Ticket t : tickets) {
            if (t.getId() == ticketId) {
                t.closeTicket();
                System.out.println("Ticket closed!");
                return;
            }
        }
        System.out.println("Ticket not found!");
    }

    public void printAllTickets() {
        for (Ticket t : tickets) {
            System.out.println(t);
        }
    }

    public void printOpenTickets() {
        for (Ticket t : tickets) {
            if (t.isOpen()) {
                System.out.println(t);
            }
        }
    }

    public void printAvailableAdmins() {
        for (Admin a : admins) {
            if (a.isAvailable()) {
                System.out.println(a);
            }
        }
    }

    public void printOfflineDevices() {
        for (Device d : devices) {
            if (!d.isOnline()) {
                System.out.println(d);
            }
        }
    }

    public void printCustomerDevices(String customerId) {
        for (Device d : devices) {
            if (d.getCustomer().getCustomerId().equals(customerId)) {
                System.out.println(d);
            }
        }
    }
}