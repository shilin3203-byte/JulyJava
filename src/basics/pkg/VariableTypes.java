package basics.pkg;

public class VariableTypes {
	public void add(){
		//Local variables
		int num1=10,num2=45,sum;
		sum=num1+num2;
		System.out.println("Sum ="+sum);
		
	}

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		/*Object Creation
		 * Class_Name Object_Name= new Class_Name();
		 */
		VariableTypes ob= new VariableTypes();
		//Calling Method/Function
		ob.add();

	}

}
