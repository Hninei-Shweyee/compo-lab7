package se311.lab.entity;

public class Organizer {
    private Long id;
    private String organizationName;
    private String address;

    public Organizer() {}

    public Organizer(Long id, String organizationName, String address) {
        this.id = id;
        this.organizationName = organizationName;
        this.address = address;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getOrganizationName() { return organizationName; }
    public void setOrganizationName(String organizationName) { this.organizationName = organizationName; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }
}
