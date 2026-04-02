public class Demo {
    public static void main(String[] args) {
        Hospitalmember m1=new Docter("Sarah Ali","D-101",40, "Cardiology",12);
        Hospitalmember m2=new Nurse("Omar Hassan","N-202",36, "ICU",false);
        Hospitalmember m3=new Labtechnician("Lina Yusuf","L-303",32, "Microbiology", 20);
        Hospitalmember m4=new Docter("Khalid Nour","D-104",45,"Neurology",15);
        Hospitalmember m5=new Nurse("Fatima Zaid","N-205",40,"Pediatrics",true);
        Hospitalmember[] staff={m1,m2,m3,m4,m5 };
        for (Hospitalmember member:staff) {
            System.out.println(member);              
            member.performingduty();
            System.out.println(member.get_id()); 
        }
	}
}