package DemoSS13;

public class Animal {
    private String breed;
    private String name;
    private Boolean gender;

    public Animal(String breed, String name, Boolean gender) {
        this.breed = breed;
        this.name = name;
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "Animal{" +
                "breed='" + breed + '\'' +
                ", name='" + name + '\'' +
                ", gender=" + gender +
                '}';
    }
}
