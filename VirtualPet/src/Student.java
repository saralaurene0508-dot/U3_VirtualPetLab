public class Student {
    private String name;
    private int gradYear;
    static private String schoolName = "Fremd HS";
    static private int numStudents = 0;

    //fpr any student doe any year
    public Student(String name, int gradYear) {
        this.name = name;
        this.gradYear = gradYear;
        numStudents++;
    }

    //for a freshman
    public Student(String name) {
        this.name = name;
        gradYear = 2030;
        numStudents++;
    }

    public String getName() {
        return name;
    }

    public int getGradYear() {
        return gradYear;
    }

    public String getSchoolName() {
        return schoolName;
    }


    //Static methods are called by the class name
    public static int getNumStudents() {
        return numStudents;
    }

    public boolean equals(Student other) {
        if (this.name == null || other.name == null) {
            return false;
        }
        return this.name.equals(other.name) && this.gradYear == other.gradYear;
    }

    //my instance methd is allowed to refer to static variables
    public String toString() {
        return name + " , grad year: " + gradYear + ", " + numStudents + " in total";
    }
}