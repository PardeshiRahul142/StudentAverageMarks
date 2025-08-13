//Create a Java program to store information of 5 students (rollNo, name, marks in 3 subjects). Perform the following:
//Accept details for each student.
//
//
//Calculate total and average marks for each student.
//
//
//Display all details including total and average.
//
//
//Explanation:
//This question helps practice creating a Student class, storing student data in an array of objects, and using logic to compute total and average marks for each student without using constructors.
package arr.obj;
import java.util.*;
class Std11
{
	private int rollNo;
	private String name;
	private float marks1;
	private float marks2;
	private float marks3;
	
	public void setRollNo(int rollNo)
	{
		this.rollNo=rollNo;
	}
	public int getRollNo()
	{
		return rollNo;
	}
	public void setName(String name)
	{
		this.name=name;
	}
	public String getName()
	{
		return name;
	}
	public void setMarks1(float marks1)
	{
		this.marks1=marks1;
	}
	public float getMarks1()
	{
		return marks1;
	}
	public void setMarks2(float marks2)
	{
		this.marks2=marks2;
	}
	public float getMarks2()
	{
		return marks2;
	}
	public void setMarks3(float marks3)
	{
		this.marks3=marks3;
	}
	public float getMarks3()
	{
		return marks3;
	}
}
class MarksAvg
{
	public void avgMarks(Std11 []s)
	{   
		float avg;
		for(int i=0;i<s.length;i++)
		{
	     	float total=(s[i].getMarks1()+s[i].getMarks2()+s[i].getMarks3());
	     	avg= total/3;
		   System.out.printf("rollno :%d  , name : %s , avg : %.2f",s[i].getRollNo() , s[i].getName() , avg);
		}
	}
}
public class StudentInformation {

	
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		Std11 s[]=new Std11[1];
		for(int i=0;i<s.length;i++)
		{
			s[i]=new Std11();
			
			System.out.println("Enter the student rollNo , name , marks1 , marks2 ,marks3");
			int r=sc.nextInt();
			sc.nextLine();
			String name=sc.nextLine();
			float m1=sc.nextInt();
			float m2=sc.nextInt();
			float m3=sc.nextInt();
			
			s[i].setRollNo(r);
			s[i].setName(name);
		    s[i].setMarks1(m1);
		    s[i].setMarks2(m2);
		    s[i].setMarks3(m3);
		}
		   MarksAvg ma=new MarksAvg();
		   ma.avgMarks(s);

	}

}
