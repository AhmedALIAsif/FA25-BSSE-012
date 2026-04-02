public class Labtechnician extends Hospitalmember {
    private String labSection;
    private int    testsPerDay;
    public Labtechnician(String name,String id,int hoursperweek,String labSection,int testsPerDay) {
        super(name,id,hoursperweek); 
        this.labSection=labSection;
        this.testsPerDay=testsPerDay;
    }
    @Override
    public double calculateworkload(){
        return (this.testsPerDay*0.25)*(this.hoursperweek/8.0);
    }
    @Override
    public void performingduty() {
        System.out.println("Lab Technician " + this.name+ " is processing " + this.testsPerDay+ " tests/day in the " + this.labSection + " lab.");
    }
    public String getLabSection(){	
	return this.labSection;  }
    public void setLabSection(String s){ 
	this.labSection=s;     }
    public int getTestsPerDay(){ 
	return this.testsPerDay; }
    public void setTestsPerDay(int t){
		this.testsPerDay = t;    }
    @Override
    public String toString() {
        return "LabTechnician{"
             + " name='"        + this.name
             + "', id='"        + this.id
             + "', labSection='" + this.labSection
             + "', testsPerDay=" + this.testsPerDay
             + ", hoursPerWeek=" + this.hoursperweek
             + ", workload="    + String.format("%.1f", calculateworkload())
             + " }";
    }
}