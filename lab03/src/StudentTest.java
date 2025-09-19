public class StudentTest{
		public static void main(String args[]){
		
		Student s1=new Student();
		Student s2=new Student("Yusra", "Sp25-BCS-140", "28 March 2006", "Johar Town" , "female");
		Student s3=new Student("Yasir", "28 March 2006", "Iqbal Town" , "male");
		Student s4=new Student("Dua", "28 Sep 2006", "Township" , "female");
		
		System.out.println(s1);
		System.out.println(s2);
		System.out.println(s3);
		System.out.println(s4);
}
}