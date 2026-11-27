package inheritance.pkg;

class Company{
	String color;
	public void brand()
	{
		System.out.println("Tata");
	}
}
class Model extends Company{
	String model="Punch";
	public void mileage()
	{
		System.out.println("Getting 15!!!");
	}
}

public class MultilevelVehicles extends Model {
	int price=1200000;
	public void delivery()
	{
		System.out.println("Please wait atleast one month!!!");
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		MultilevelVehicles ob=new MultilevelVehicles();
		System.out.println("Vehicles summary\n====================");
		
		//Variables
		System.out.println("Vehicle color:"+(ob.color="Red"));
		System.out.println("Model :"+ob.model);
		System.out.println("Price :"+ob.price+"\n");
		
		//Methods
		ob.brand();
		ob.mileage();
		ob.delivery();
		

	}

}
