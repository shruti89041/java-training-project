public class StudentRegistration {

    public void registerStudent() {

        System.out.println(
            "Student registered successfully"
        );
    }

    public static void main(String[] args) {

        StudentRegistration registration =
            new StudentRegistration();

        registration.registerStudent();
    }
}
