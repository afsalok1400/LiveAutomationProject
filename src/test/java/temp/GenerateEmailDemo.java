package temp;

import java.util.Date;

public class GenerateEmailDemo {

	public String genEmail() {
		// TODO Auto-generated method stub
		
		Date date=new Date();
		
		String dateString=date.toString();
		String dateWithoutSpace=dateString.replaceAll(" ", "");
		String dateWithoutColumn=dateWithoutSpace.replaceAll(":", "");
		String Email=dateWithoutColumn+"@gmail.com";
		
		return Email;

	}

}
