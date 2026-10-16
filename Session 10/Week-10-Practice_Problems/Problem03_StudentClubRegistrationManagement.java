import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

public class Problem03_StudentClubRegistrationManagement {
    static class Student {
        private final String rollNumber;
        private final String name;

        public Student(String rollNumber, String name) {
            this.rollNumber = Objects.requireNonNull(rollNumber);
            this.name = Objects.requireNonNull(name);
        }

        public String getName() {
            return name;
        }

        @Override
        public boolean equals(Object object) {
            if (this == object) {
                return true;
            }

            if (!(object instanceof Student)) {
                return false;
            }

            Student other = (Student) object;
            return rollNumber.equals(other.rollNumber);
        }

        @Override
        public int hashCode() {
            return rollNumber.hashCode();
        }
    }

    static class Club {
        private final Set<Student> members = new HashSet<>();

        public void add(Student student) {
            if (members.add(student)) {
                System.out.println("Added");
            } else {
                System.out.println("duplicate rejected");
            }
        }

        public int memberCount() {
            return members.size();
        }

        public boolean contains(Student student) {
            return members.contains(student);
        }
    }

    public static void main(String[] args) {
        Club club = new Club();

        club.add(new Student("21CS01", "Asha"));
        club.add(new Student("21CS01", "Asha"));
        club.add(new Student("21CS02", "Ravi"));

        System.out.println("member count " + club.memberCount());

        System.out.println("contains: "
                + club.contains(new Student("21CS02", "Ravi")));

        System.out.println("contains: "
                + club.contains(new Student("21CS03", "Priya")));
    }
}