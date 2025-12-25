
public class StudentDao {
	private static Student[] stud;

	private static int cnt;
	static {
		     //to initialze from next index
			stud= new Student[10];
			stud[0]= new Student(100,"Max",50,60,70);
			stud[1]= new Student(100,"Max",50,60,70);
			stud[2]= new Student(100,"Max",50,60,70);
			stud[3]= new Student(100,"Max",50,60,70);
			stud[4]= new Student(100,"Max",50,60,70);
			cnt=5;

	}

		public static void addStudent(Student ob1) {
			// TODO Auto-generated method stub
			stud[cnt]=ob1;
			cnt++;
		}
		
}
