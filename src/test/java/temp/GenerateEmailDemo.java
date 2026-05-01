package temp;

import java.util.Date;

public class GenerateEmailDemo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Date date=new Date();
		
		String dateString=date.toString();
		String dateWithoutSpace=dateString.replaceAll(" ", "");
		String dateWithoutColumn=dateWithoutSpace.replaceAll(":", "");
		String Email=dateWithoutColumn+"@gmail.com";
		
		System.out.println(Email);

	}

}
