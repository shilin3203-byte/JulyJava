package encapsulation.pkg;

public class Studentdisplay {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Studentdetails ob=new Studentdetails();
		ob.setValues("Shilin@gmail.com", "shilin123");
		System.out.println("Email : "+(ob.getEmail()));
		System.out.println("Password : "+(ob.getPassword()));

	}

}
