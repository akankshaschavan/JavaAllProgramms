
public class Employee {
	private int id;
	private String name;
	private Float basicSalary;
	private Float da;
	private Float hra;
	private Float tax;
	private Float totalSalary;
	private Boolean setIsSalarySlip = false;
	public Employee() {
		super();
	}
	public Employee(int id, String name, Float basicSalary, Float da, Float hra, Float tax, Float totalSalary,
			Boolean isSalarySlip) {
		super();
		this.id = id;
		this.name = name;
		this.basicSalary = basicSalary;
		this.da = da;
		this.hra = hra;
		this.tax = tax;
		this.totalSalary = totalSalary;
		this.setIsSalarySlip = isSalarySlip;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	public Float getBasicSalary() {
		return basicSalary;
	}
	public void setBasicSalary(Float basicSalary) {
		this.basicSalary = basicSalary;
	}
	public Float getDa() {
		return da;
	}
	public void setDa(Float da) {
		this.da = da;
	}
	public Float getHra() {
		return hra;
	}
	public void setHra(Float hra) {
		this.hra = hra;
	}
	public Float getTax() {
		return tax;
	}
	public void setTax(Float tax) {
		this.tax = tax;
	}
	public Float getTotalSalary() {
		return totalSalary;
	}
	
	public Boolean getIsSalarySlip() {
		return setIsSalarySlip;
	}
	public void setIsSalarySlip(Boolean IsSalarySlip) {
		this.setIsSalarySlip = IsSalarySlip;
	}
	@Override
	public String toString(){
		return "\nID             :" +id
				+"\nName         :" +name
				+"\nBasic Salary :"+basicSalary
				+"\nDA           :"+da
				+"\nHRA          :"+hra
				+"\nTAX          :"+tax
				+"\nTotal Salary :"+totalSalary;
				
				
		
	}
	
	
	

}
