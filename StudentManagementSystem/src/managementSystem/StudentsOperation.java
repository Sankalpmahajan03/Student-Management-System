package managementSystem;
import java.util.Scanner;

public class StudentsOperation implements StudentsOperationsInterface{

	private DynamicArray students = new DynamicArray();
    private Scanner sc = new Scanner(System.in);

    @Override
    public void addStudents() {
        System.out.println("Enter name of student:");
        String name = sc.next();

        System.out.println("Enter roll number:");
        int rollno = sc.nextInt();

        if (students.contains(rollno)) {
            System.out.println("Student with this roll number already exists!");
            return;
        }

        System.out.println("Enter total number of subjects:");
        int subjects = sc.nextInt();
        double[] marks = new double[subjects];

        for (int i = 0; i < subjects; i++) {
            System.out.print("Enter marks for subject " + (i + 1) + ": ");
            marks[i] = sc.nextDouble();
        }

        Student stu = new Student(name, rollno, marks);
        students.add(stu);

        System.out.println("Student added successfully!");
    }

    @Override
    public void deleteStudents() {
    	 System.out.println("Enter roll number to delete:");
         int rollno = sc.nextInt();
         students.delete(rollno);
    }

    @Override
    public void updateStudents() {
        int choice;
        do {
            System.out.println("\n--- Update Student Details ---");
            System.out.println("1. Update Name of Student");
            System.out.println("2. Update Roll Number of Student");
            System.out.println("3. Update Marks of Student");
            System.out.println("4. Exit");
            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1: {
                    System.out.print("Enter roll number of student whose name you want to update: ");
                    int roll = sc.nextInt();
                    boolean found = false;

                    for (int i = 0; i < students.size; i++) {
                        Student s = students.elements[i];
                        if (s.getRollno() == roll) {
                            sc.nextLine(); // clear input buffer
                            System.out.print("Enter new name: ");
                            String newName = sc.nextLine();
                            s.setName(newName);
                            System.out.println("Name updated successfully!");
                            found = true;
                            break;
                        }
                    }

                    if (!found)
                        System.out.println("Student not found!");
                    break;
                }

                case 2: {
                    System.out.print("Enter current roll number: ");
                    int oldRoll = sc.nextInt();
                    boolean found = false;

                    for (int i = 0; i < students.size; i++) {
                        Student s = students.elements[i];
                        if (s.getRollno() == oldRoll) {
                            System.out.print("Enter new roll number: ");
                            int newRoll = sc.nextInt();
                            if (!students.contains(newRoll)) {
                                s.setRollno(newRoll);
                                System.out.println("Roll number updated successfully!");
                            } else {
                                System.out.println("Roll number already exists!");
                            }
                            found = true;
                            break;
                        }
                    }

                    if (!found)
                        System.out.println("Student not found!");
                    break;
                }

                case 3: {
                    System.out.print("Enter roll number to update marks: ");
                    int roll = sc.nextInt();
                    boolean found = false;

                    for (int i = 0; i < students.size; i++) {
                        Student s = students.elements[i];
                        if (s.getRollno() == roll) {
                            System.out.print("Enter number of subjects: ");
                            int n = sc.nextInt();
                            double[] marks = new double[n];
                            for (int j = 0; j < n; j++) {
                                System.out.print("Enter marks for subject " + (j + 1) + ": ");
                                marks[j] = sc.nextDouble();
                            }
                            s.setMarks(marks);
                            System.out.println("Marks updated successfully!");
                            found = true;
                            break;
                        }
                    }

                    if (!found)
                        System.out.println("Student not found!");
                    break;
                }

                case 4:
                    System.out.println("Exiting update menu...");
                    break;

                default:
                    System.out.println("Invalid choice! Please enter between 1–4.");
            }
        } while (choice != 4);
    }

   
    @Override
    public void searchStudents() {
        System.out.println("\n Search Student ---");
        System.out.println("1. Search by Roll Number");
        System.out.println("2. Search by Name");
        System.out.print("Enter your choice: ");
        int choice = sc.nextInt();
        sc.nextLine(); // clear buffer

        boolean found = false;

        switch (choice) {
            case 1: {
                System.out.print("Enter roll number: ");
                int roll = sc.nextInt();

                for (int i = 0; i < students.size; i++) {
                    Student s = students.elements[i];
                    if (s.getRollno() == roll) {
                        System.out.println("\n Student Found!");
                        s.display();
                        found = true;
                        break;
                    }
                }

                if (!found)
                    System.out.println("No student found with roll number " + roll);
                break;
            }

            case 2: {
                System.out.print("Enter name: ");
                String name = sc.nextLine();

                for (int i = 0; i < students.size; i++) {
                    Student s = students.elements[i];
                    if (s.getName().equalsIgnoreCase(name)) {
                        System.out.println("\n Student Found!");
                        s.display();
                        found = true;
                    }
                }

                if (!found)
                    System.out.println("No student found with name \"" + name + "\"");
                break;
            }

            default:
                System.out.println("Invalid choice! Please enter 1 or 2.");
        }
    }


    public void displayAll() {
        students.displayAll();
    }


}
