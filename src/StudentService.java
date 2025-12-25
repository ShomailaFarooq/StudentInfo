import java.util.Scanner;

//accept data from user
public class StudentService {
	public static void inputStudent(){
		Scanner sc=new Scanner(System.in);
		System.out.println("enter id");
		int sid=sc.nextInt();
		System.out.println("enter name");
		String nm=sc.next();
		System.out.println("enter marks1");
		double mk1=sc.nextDouble();
		System.out.println("enter marks2");
		double mk2=sc.nextDouble();
		System.out.println("enter marks3");
		double mk3=sc.nextDouble();
		Student ob1=new Student(sid,nm,mk1,mk2,mk3);
		StudentDao.addStudent(ob1);
	}
	
	
		

	
	
	/*public static void createStudentArray(int num) {
		StudentDao.createStudentArray(num);
	}*/

}
