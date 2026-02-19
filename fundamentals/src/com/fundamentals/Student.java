package com.fundamentals;

public class Student {
     String Student_Name;
     int Student_id;
     int Student_age;
     char gender;
     int sub1,sub2,sub3,sub4;
      
     int Caluculatesum() {
    	 return sub1+sub2+sub3+sub4;
     }
      double CaluculateAverage() {
    	  return Caluculatesum()/4.0;
     
     }
      
     void displayDetails() {
    	 System.out.println("Student Name:"+Student_Name);
    	 System.out.println("Student ID:"+Student_id);
    	 System.out.println("Student Age:"+Student_age);
    	 System.out.println("Gender:"+ gender);
    	 System.out.println("Total Marks:"+Caluculatesum());
    	 System.out.println("Average Marks:"+CaluculateAverage());
    	 System.out.println("-------------------------------------------------------");
     }
      
	public static void main(String[] args) {
		Student s1 = new Student();
		s1.Student_Name="Gayathri";
		s1.Student_id=1;
		s1.Student_age=25;
		s1.gender='F';
		s1.sub1=80;
		s1.sub2=85;
		s1.sub3=75;
	    s1.sub4=70;
		
	    Student s2 = new Student();
		s2.Student_Name="Vamshi";
		s2.Student_id=2;
		s2.Student_age=28;
		s2.gender='M';
		s2.sub1=86;
		s2.sub2=84;
		s2.sub3=79;
	    s2.sub4=76;
	    
	    System.out.println("======STUDENT DETAILS=======");
	    s1.displayDetails();
	    s2.displayDetails();

	}

}
