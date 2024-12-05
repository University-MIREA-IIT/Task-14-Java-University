import java.util.Iterator;

class Student {
    private String name;
    private int age;

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void display() {
        System.out.println("Name: " + name + " Age: " + age);
    }
}

class StudentRepository {
    private Student[] students = {
        new Student("John", 22),
        new Student("Doe", 23),
        new Student("Jane", 24)
    };

    public Iterator<Student> getIterator() {
        return new ArrayIterator();
    }

    private class ArrayIterator implements Iterator<Student> {
        private int index = 0;

        public boolean hasNext() {
            return index < students.length;
        }

        public Student next() {
            return students[index++];
        }
    }
}

public class Main {
    public static void main(String[] args) {
        StudentRepository studentRepository = new StudentRepository();
        Iterator<Student> iterator = studentRepository.getIterator();

        while (iterator.hasNext()) {
            Student student = iterator.next();
            student.display();
        }
    }
}