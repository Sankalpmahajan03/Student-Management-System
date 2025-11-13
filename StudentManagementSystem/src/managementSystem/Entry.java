package managementSystem;
import java.util.Scanner;
public class Entry {

	public static void main(String[] args) {
		Scanner sc = new Scanner (System.in);
		
           StudentsOperation stu = new StudentsOperation();

		int choice;
		do {
			System.out.println("Enter 1 to add Student!");
			System.out.println("Enter 2 to delete Student!");
			System.out.println("Enter 3 to update Student!");
			System.out.println("Enter 4 to search Student!");
			System.out.println("Enter 5 to display all Student!");
			System.out.println("Enter the choice!");
			choice = sc.nextInt();
			
			switch(choice) {
			case 1:{
				stu.addStudents();
				break;
			}
			case 2:{
				stu.deleteStudents();
				break;
			}
			case 3:{
				stu.updateStudents();
				break;
			}
			case 4:{
				stu.searchStudents();
				break;
			}
			case 5:{
				stu.displayAll();
				break;
			}
			default :{
				System.out.println("Enter a valid choice!");
				break;
			}
			}
		}while(choice<6);
		
	}

}
