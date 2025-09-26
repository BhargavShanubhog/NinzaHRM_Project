package GenericUtility;

import java.sql.Date;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Random;

public class JavaUtility {
	public int getRandomNumber() {
		Random random=new Random();
		int randomNumber=random.nextInt(5000);
		return randomNumber;
	}
	
	public int getRandomExperience() {
		Random random=new Random();
		int randomNumber=random.nextInt(10);
		return randomNumber;
	}
	
	public String getSystemdateYYYYDDMM() {
		
		Date d = new Date(0);
	    SimpleDateFormat sim = new SimpleDateFormat("yyyy-MM-dd");
	    return sim.format(d);
	}
	
	public String getSystemdateYYYYDDMM(int days) {
		
		Date d = new Date(days);
	    Calendar cal = Calendar.getInstance();
	    cal.setTime(d);
	    cal.add(Calendar.DAY_OF_MONTH, 30);
	    SimpleDateFormat sim = new SimpleDateFormat("yyyy-MM-dd");
	    return sim.format(cal.getTime());
	}
		
}
