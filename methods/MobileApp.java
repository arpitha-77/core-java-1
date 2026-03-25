class MobileApp{
public static void register(String patientName, String symptom){
	System.out.println("Register started");
Reception.book(patientName,symptom);
}
}