
public class HoD extends Teacher {
	private int workingHours;
	private int cntHolidays;
	private String qualification;
	private String exam;
	public HoD() {
		super();
		// TODO Auto-generated constructor stub
	}
	public HoD(String name, int age, String address, String mob, String dob, int id, String dept, float salary,
			String subject, int exp, int workingHours, int cntHolidays, String qualification, String exam) {
		super(name, age, address, mob, dob, id, dept, salary, subject, exp);
		this.workingHours = workingHours;
		this.cntHolidays = cntHolidays;
		this.qualification = qualification;
		this.exam = exam;
	}
	public int getWorkingHours() {
		return workingHours;
	}
	public void setWorkingHours(int workingHours) {
		this.workingHours = workingHours;
	}
	public int getCntHolidays() {
		return cntHolidays;
	}
	public void setCntHolidays(int cntHolidays) {
		this.cntHolidays = cntHolidays;
	}
	public String getQualification() {
		return qualification;
	}
	public void setQualification(String qualification) {
		this.qualification = qualification;
	}
	public String getExam() {
		return exam;
	}
	public void setExam(String exam) {
		this.exam = exam;
	}
	@Override
	public String toString() {
		return "HoD [workingHours=" + workingHours + ", cntHolidays=" + cntHolidays + ", qualification=" + qualification
				+ ", exam=" + exam + ", toString()=" + super.toString() + "]";
	}
	 
	
	

}
