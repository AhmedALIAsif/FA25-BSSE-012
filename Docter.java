public class Docter extends Hospitalmember{
	private String specialization;
	private int patientsperday;
	public Docter(String name,String id,int hoursperweek,String specialization,int patientsperday){
		super(name,id,hoursperweek);
		this.specialization=specialization;
		this.patientsperday=patientsperday;
	}
	@Override
	public double calculateworkload(){
	return(double) this.patientsperday*(this.hoursperweek/5);}
	@Override
	public void performingduty(){
		System.out.println("Dr. "+ this.name + " is examing patients in" + this.specialization + "department");
	}
	public String getspecialization(){
	return this.specialization;}
	public void setspecialization(String s){
	this.specialization=s;}
	public int getpatientsperday(){
	return this.patientsperday;}
	public void setpatientsperday(int p){
	this.patientsperday=p;}
	@Override
	public String toString(){
		return "Docter { "
		+ "name=" + this.name
		+ ",ID=" +this.id
		+ ",specialization=" + this.specialization
		+ ",Patients/day=" + this.patientsperday
		+ ",Hours/week=" + this.hoursperweek
		+ ",Workload=" + String.format("%.1f",calculateworkload())
		+ "}";
	}
}