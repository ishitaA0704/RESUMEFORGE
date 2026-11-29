package resumeforge.model;

public class PersonalInfo {
    private String name;
    private String email;
    private String phone;
    private String address;
    private String linkedin;
    private String summary;

    public PersonalInfo() {}

    public PersonalInfo(String name, String email, String phone, String address, String linkedin, String summary) {
        this.name = name;
        this.email = email;
        this.phone = phone;
        this.address = address;
        this.linkedin = linkedin;
        this.summary = summary;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getPhone() { return phone; }
    public void setPhone(String phone) { this.phone = phone; }

    public String getAddress() { return address; }
    public void setAddress(String address) { this.address = address; }

    public String getLinkedin() { return linkedin; }
    public void setLinkedin(String linkedin) { this.linkedin = linkedin; }

    public String getSummary() { return summary; }
    public void setSummary(String summary) { this.summary = summary; }

    @Override
    public String toString() {
        return "Name: " + name + " | Email: " + email + " | Phone: " + phone
                + " | Address: " + address + " | LinkedIn: " + linkedin;
    }
}
