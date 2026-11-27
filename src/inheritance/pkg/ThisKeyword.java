package inheritance.pkg;

public class ThisKeyword {
	//Instance vcariables
	String username;
	String  password;
	
	public ThisKeyword(String username,String password)
	{
		this.username=username;
		this.password=password;
	}
	public void display()
	{
		System.out.println("User name :"+username);
		System.out.println("User name :"+password);
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ThisKeyword ob=new ThisKeyword("abc@gmail.com", "abc@123");
		ob.display();
		

	}

}
