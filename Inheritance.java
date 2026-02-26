public class Inheritance {
    public static void main(String[] args) {
        // You can test your classes here if needed.
    }
}

class Person {
    private String firstName;
    private String lastName;
    private String gender;

    public Person() {
        this("", "", "");
    }

    public Person(String firstName, String lastName, String gender) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.gender = gender;
    }

    public String getFirstName() {
        return firstName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public String getLastName() {
        return lastName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }

    public String getGender() {
        return gender;
    }

    public void setGender(String gender) {
        this.gender = gender;
    }

    @Override
    public String toString() {
        return "Person[firstName=" + firstName + ", lastName=" + lastName + ", gender=" + gender + "]";
    }

    public boolean equals(Person p) {
        if (p == null) return false;

        if (firstName == null) {
            if (p.firstName != null) return false;
        } else if (!firstName.equals(p.firstName)) {
            return false;
        }

        if (lastName == null) {
            if (p.lastName != null) return false;
        } else if (!lastName.equals(p.lastName)) {
            return false;
        }

        if (gender == null) {
            return p.gender == null;
        }

        return gender.equals(p.gender);
    }
}

class Teacher extends Person {
    private String department;
    private String courses;

    public Teacher() {
        this("", "", "", "", "");
    }

    public Teacher(String firstName, String lastName, String gender, String department, String courses) {
        super(firstName, lastName, gender);
        this.department = department;
        this.courses = courses;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public String getCourses() {
        return courses;
    }

    public void setCourses(String courses) {
        this.courses = courses;
    }

    @Override
    public String toString() {
        return "Teacher[" + super.toString() + ", department=" + department + ", courses=" + courses + "]";
    }

    public boolean equals(Teacher t) {
        if (t == null) return false;
        if (!super.equals(t)) return false;

        if (department == null) {
            if (t.department != null) return false;
        } else if (!department.equals(t.department)) {
            return false;
        }

        if (courses == null) {
            return t.courses == null;
        }
        return courses.equals(t.courses);
    }
}

class Student extends Person {
    private String studentId;

    public Student() {
        this("", "", "", "");
    }

    public Student(String firstName, String lastName, String gender, String studentId) {
        super(firstName, lastName, gender);
        this.studentId = studentId;
    }

    public String getStudentId() {
        return studentId;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    @Override
    public String toString() {
        return "Student[" + super.toString() + ", studentId=" + studentId + "]";
    }

    public boolean equals(Student s) {
        if (s == null) return false;
        if (!super.equals(s)) return false;

        if (studentId == null) {
            return s.studentId == null;
        }
        return studentId.equals(s.studentId);
    }
}
