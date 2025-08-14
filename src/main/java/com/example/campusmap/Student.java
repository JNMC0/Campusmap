package com.example.campusmap;



public class Student {
    private String name;
    private Dorm dorm;
    private String studentId;
    private String email;


    public Student(String name, Dorm dorm) {
        this.name = name;
        this.dorm = dorm;
        this.studentId = generateStudentId();
        this.email = generateEmail();
    }


    public Student(String name, Dorm dorm, String studentId, String email) {
        this.name = name;
        this.dorm = dorm;
        this.studentId = studentId;
        this.email = email;
    }


    public String getName() {
        return name;
    }

    public Dorm getDorm() {
        return dorm;
    }

    public String getStudentId() {
        return studentId;
    }

    public String getEmail() {
        return email;
    }


    public void setName(String name) {
        this.name = name;
        this.email = generateEmail();
    }

    public void setDorm(Dorm dorm) {
        this.dorm = dorm;
    }

    public void setStudentId(String studentId) {
        this.studentId = studentId;
    }

    public void setEmail(String email) {
        this.email = email;
    }


    public double getX() {
        return dorm != null ? dorm.getX() : 0;
    }


    public double getY() {
        return dorm != null ? dorm.getY() : 0;
    }


    public double distanceTo(Student other) {
        if (this.dorm == null || other.dorm == null) {
            return Double.MAX_VALUE;
        }
        return this.dorm.distanceTo(other.dorm);
    }


    public double distanceToPoint(double pointX, double pointY) {
        if (this.dorm == null) {
            return Double.MAX_VALUE;
        }
        return this.dorm.distanceToPoint(pointX, pointY);
    }


    public boolean livesInSameDormAs(Student other) {
        return this.dorm != null && this.dorm.equals(other.dorm);
    }


    private String generateStudentId() {
        if (name == null || name.trim().isEmpty()) {
            return "STU000";
        }

        String[] nameParts = name.trim().split("\\s+");
        StringBuilder id = new StringBuilder("STU");

        for (String part : nameParts) {
            if (!part.isEmpty()) {
                id.append(part.substring(0, 1).toUpperCase());
            }
        }


        id.append(String.format("%03d", (int)(Math.random() * 1000)));

        return id.toString();
    }


    private String generateEmail() {
        if (name == null || name.trim().isEmpty()) {
            return "estudiante@campus.edu";
        }

        String cleanName = name.toLowerCase()
                .replaceAll("[^a-z\\s]", "")
                .replaceAll("\\s+", ".");

        return cleanName + "@campus.edu";
    }

    @Override
    public String toString() {
        return String.format("Student{name='%s', dorm='%s', id='%s', email='%s'}",
                name,
                dorm != null ? dorm.getName() : "Sin dormitorio",
                studentId,
                email);
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;

        Student student = (Student) obj;
        return studentId != null ? studentId.equals(student.studentId) : student.studentId == null;
    }

    @Override
    public int hashCode() {
        return studentId != null ? studentId.hashCode() : 0;
    }
}