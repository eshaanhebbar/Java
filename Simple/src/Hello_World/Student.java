package Hello_World;

public class Student {
	private String name;
	private int grade;
	
	public Student() {
		this.name = "Eshaan";
		this.grade = 9;
	}
	
	public Student (String name, int grade) {
		this.name = name;
		this.grade = grade;
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Student s1 = new Student();
		Student s2 = new Student("Sridevi", 9);
		System.out.println(s1.name + s1.grade);
		System.out.println(s2.name + s2.grade);
		System.out.println("Student 1 : " + s1.name + ":" + s1.grade);
		System.out.println("Student 2: " + s2.name + ":" + s2.grade);
		
		

	}

}
