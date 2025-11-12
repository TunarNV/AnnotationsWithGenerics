import user.entity.Student;
import user.entity.User;
import user.serviceimpl.ShowIgnoreCaseImpl;

public class Main {
    public static void main(String[] args) throws IllegalAccessException {
        User user = new User("tunar", "namazov", 25);
        Student student = new Student("rehman", "vahabov",24);
        ShowIgnoreCaseImpl userShowIgnoreCase = new ShowIgnoreCaseImpl();
        userShowIgnoreCase.ShowIgnoreCase(user, student);
        System.out.println(user);
        System.out.println(student);
    }
}