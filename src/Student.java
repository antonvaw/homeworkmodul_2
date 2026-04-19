import java.util.List;

public class Student {
    private String lastName;
    private String firstName;
    private List<Book> list;

    public Student(String lastName, String firstName, List<Book> list) {
        this.lastName = lastName;
        this.firstName = firstName;
        this.list = list;
    }

    public String getLastName() {
        return lastName;
    }

    public String getFirstName() {
        return firstName;
    }

    public List<Book> getList() {
        return list;
    }

    @Override
    public String toString() {
        return "Student: " +
                "lastName " + lastName +
                ", firstName='" + firstName +
                ", list " + list + "}";
    }
}
