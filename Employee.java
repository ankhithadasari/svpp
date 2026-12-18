package svpp;

public class Employee {
	String name;
	String college;
	int age=20;
	Employee(String name,String college){
		this.name=name;
		this.college=college;
	}
	
	void display() {
		System.out.println(name);
		System.out.println(college);
		System.out.println(age);
		
	}
	public static void main(String[] args) {
		Employee e=new Employee("Ankitha","Svpcet");
		e.display();
		
		
	}

}