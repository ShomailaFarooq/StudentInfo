
public class Student {
	  private int id;
	  private String name;
	  private static double passpercent;
	  private double m1;
	  private double m2;
	  private double m3;
	  
	  static {
		  passpercent=35;
	  }
	  
	  //default constructor
	  public Student()
	  {
		    id = 0;
			name = "";
			m1 = 0.0;
			m2 = 0.0;
			m3 = 0.0;
	  }
	  
	  
	  //parameterized constructor
	public Student(int id, String name, double m1, double m2, double m3) {
		super();
		this.id = id;
		this.name = name;
		this.m1 = m1;
		this.m2 = m2;
		this.m3 = m3;
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public double getM1() {
		return m1;
	}

	public void setM1(double m1) {
		this.m1 = m1;
	}

	public double getM2() {
		return m2;
	}

	public void setM2(double m2) {
		this.m2 = m2;
	}

	public double getM3() {
		return m3;
	}

	public void setM3(double m3) {
		this.m3 = m3;
	}
	  //calculate percent
	public double calculatePer()
	{
		double per=(m1+m2+m3)/3;
		return per;
	}
	  

}
