package managementSystem;

public class DynamicArray {
    protected Student[] elements;
    protected int size;

    DynamicArray() {
        elements = new Student[5];
        size = 0;
    }

    public void add(Student stu) {
        if (!contains(stu.getRollno())) {
            if (size == elements.length) {
                resize();
            }
            elements[size++] = stu;
            System.out.println("Student added successfully!");
        } else {
            System.out.println("Student with roll number " + stu.getRollno() + " already exists.");
        }
    }

    public void resize() {
        int newCapacity = elements.length * 2;
        Student[] newArray = new Student[newCapacity];
        for (int i = 0; i < elements.length; i++) {
            newArray[i] = elements[i];
        }
        elements = newArray;
        System.out.println("Array resized to capacity " + newCapacity);
    }

    public boolean contains(int rollno) {
        for (int i = 0; i < size; i++) {
            if (elements[i].getRollno() == rollno)
                return true;
        }
        return false;
    }

    // Delete student by roll number
    public void delete(int rollno) {
        for (int i = 0; i < size; i++) {
            if (elements[i].getRollno() == rollno) {
                // Shift elements left
                for (int j = i; j < size - 1; j++) {
                    elements[j] = elements[j + 1];
                }
                elements[--size] = null;
                System.out.println("Student with roll number " + rollno + " deleted successfully!");
                return;
            }
        }
        System.out.println("Student not found with roll number " + rollno);
    }

    // 📋 Display all students
    public void displayAll() {
        if (size == 0) {
            System.out.println("No students available.");
            return;
        }
        for (int i = 0; i < size; i++) {
            elements[i].display();
            System.out.println("----------------------");
        }
    }
}
