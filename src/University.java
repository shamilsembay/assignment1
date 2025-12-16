public class University {
    private String name;
    private String city;

    public University(String name, String city) {
        this.name = name;
        this.city = city;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public void show() {
        System.out.println(name + " " + city);
    }

    public boolean equals(University u) {
        return name.equals(u.name) && city.equals(u.city);
    }
}
