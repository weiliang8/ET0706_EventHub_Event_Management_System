package application;

public class User extends LoginInfo{
	private String residentialarea;
	private int age;

	public String getResidentialarea() {
		return residentialarea;
	}

	public void setResidentialarea(String residentialarea) {
		this.residentialarea = residentialarea;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	User(int id,String username,  String password,String email,String residentialarea,int age,String type) {
		super(id,username, email, password,type);
		this.residentialarea= residentialarea;
		this.age=age;
	}
	
	
}
