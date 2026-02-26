package BTTH_SS13;

public class Patient {
    private int id;
    private String name;
    private int age;
    private String gender;
    private String pathology;

    public Patient() {
    }

    public Patient(int id, String name, int age, String gender, String pathology) {
        this.id = id;
        this.name = name;
        this.age = age;
        this.gender = gender;
        this.pathology = pathology;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    public String getPathology() {
        return pathology;
    }

    public void setPathology(String pathology) {
        this.pathology = pathology;
    }

    @Override
    public String toString() {
        return "Patient{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", age=" + age +
                ", gender='" + gender + '\'' +
                ", pathology='" + pathology + '\'' +
                '}';
    }
}
