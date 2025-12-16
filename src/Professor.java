public class Professor {
    private String name;
    private String department;

    public Professor(String name, String department) {
        this.name = name;
        this.department = department;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public void show() {
        System.out.println(name + " " + department);
    }

    public boolean equals(Professor p) {
        return name.equals(p.name) && department.equals(p.department);
    }
}
