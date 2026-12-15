import java.util.ArrayList;

class Developer {

    String empId, name, email;

    Developer(String empId, String name, String email) {

        this.empId = empId;
        this.name = name;
        this.email = email;
    }

    void display() {

        System.out.println(empId + " | " + name + " | " + email);
    }

    // Inbuilt Developer List

    static ArrayList<Developer> developersList = new ArrayList<>();

    static {

        developersList.add(new Developer("EMP101", "Devesh", "devesh@gmail.com"));
        developersList.add(new Developer("EMP102", "Atharva", "atharva@gmail.com"));
        developersList.add(new Developer("EMP103", "Talha", "talha@gmail.com"));
        developersList.add(new Developer("EMP104", "Kanak", "kanak@gmail.com"));
        developersList.add(new Developer("EMP105", "Durvesh", "durvesh@gmail.com"));
        developersList.add(new Developer("EMP106", "Pranay", "pranay@gmail.com"));
        developersList.add(new Developer("EMP107", "Neha", "neha@gmail.com"));
        developersList.add(new Developer("EMP108", "Karan", "karan@gmail.com"));
        developersList.add(new Developer("EMP109", "Pooja", "pooja@gmail.com"));
        developersList.add(new Developer("EMP110", "Arjun", "arjun@gmail.com"));

    }

}