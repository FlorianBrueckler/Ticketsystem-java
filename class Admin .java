class Admin {
    private String name;
    private String specialization;
    private boolean available;

    public Admin(String name, String specialization) {
        if (name == null || name.isEmpty())
            throw new IllegalArgumentException("Admin-Name darf nicht leer sein!");
        if (specialization == null || specialization.isEmpty())
            throw new IllegalArgumentException("Spezialisierung darf nicht leer sein!");

        this.name = name;
        this.specialization = specialization;
        this.available = true; // standardmäßig verfügbar
    }

    public String getName() { return name; }
    public String getSpecialization() { return specialization; }
    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    @Override
    public String toString() {
        return name + " (" + specialization + ") [Available: " + available + "]";
    }
}