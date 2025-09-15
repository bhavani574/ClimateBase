package cb.webDriverUtility;

import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Random;

public class JavaUtility {
	public int getRandomNumber() {
		Random r = new Random();
		int randnum = r.nextInt();
		return randnum;
	}

	public String getSystemDateYYYYDDMM() {
		Date d = new Date();
		SimpleDateFormat s = new SimpleDateFormat("yyyy-MM-dd");
		String date = s.format(d);
		return date;
	}

	public String getRequestDateYYYYDDMM(int days) {
		Date d = new Date();
		SimpleDateFormat s = new SimpleDateFormat("yyyy-MM-dd");
		String date = s.format(d);

		Calendar c = s.getCalendar();
		c.add(Calendar.DAY_OF_MONTH, 30);
		String reqDate = s.format(c.getTime());
		return reqDate;
	}

}
