public abstract class Hospitalmember{
	protected String name;
	protected String id;
	protected int hoursperweek;
	public Hospitalmember(String name,String id,int hoursperweek){
		this.name=name;
		this.id=id;
		this.hoursperweek=hoursperweek;
	}
	public abstract double calculateworkload();
	public abstract void performingduty();
	public void displayprofile(){
		System.out.println(" Name : " + this.name);
		System.out.println(" id  : " + this.id);
		System.out.println(" Hours/week : " + this.hoursperweek);
	}
	public void addextrahours(int extra){
		this.hoursperweek=hoursperweek+extra;
	}
	public final String getid(){
		return "name" + this.name + "| ID : " + this.id;}
	public String getname(){
	return this.name;}
	public String get_id(){
		return this.id;}
	public int gethoursper(){
		return this.hoursperweek;}
	public void sethoursperweek(int hors){
		this.hoursperweek=hors;}
	@Override
	public abstract String toString();
}