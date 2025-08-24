import java.util.*;
import java.util.stream.Collectors;

class Student
{
    private String name;
    private int age;

    public Student(String name, int age)
    {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

}
public class ListToMap
{
    public static void main(String[] args)
    {
        List<Student> students = Arrays.asList(new Student("Jyothish",21),
                                               new Student("venky",98),
                                               new Student("venky",96)
                                        );

        Map<String, Integer> map= students.stream()
            .collect(Collectors.toMap(Student::getName, Student::getAge, (existing, replacement)->replacement));
        System.out.println(map);
    }
}
