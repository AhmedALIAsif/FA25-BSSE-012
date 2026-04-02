public class Nurse extends Hospitalmember {
    private String  ward;
    private boolean isHeadNurse;
    public Nurse(String name,String id,int hoursperweek,String ward,boolean isHeadNurse) {
        super(name,id,hoursperweek);    
        this.ward=ward;
        this.isHeadNurse=isHeadNurse;
    }
    @Override
    public double calculateworkload() {
        double base=this.hoursperweek*1.2;
        return this.isHeadNurse?base*1.3:base;
    }
    @Override
    public void performingduty() {
        String role=this.isHeadNurse?"Head Nurse":"Nurse";
        System.out.println(role + " " + this.name+ " is managing patient care in the " + this.ward + " ward.");
    }
    public String getWard(){ 
	return this.ward;        }
    public void setWard(String w){ 
	this.ward=w;           }
    public boolean isHeadNurse(){ 
	return this.isHeadNurse; }
    public void setHeadNurse(boolean h) { 
	this.isHeadNurse=h;}
    public String toString() {
        return "Nurse{"
             + " name='"        + this.name
             + "', id='"        + this.id
             + "', ward='"      + this.ward
             + "', isHeadNurse=" + this.isHeadNurse
             + ", hoursPerWeek=" + this.hoursperweek
             + ", workload="    + String.format("%.1f", calculateworkload())
             + " }";
    }
}