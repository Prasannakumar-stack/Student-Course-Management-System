package StudentCourseManagement;

import java.util.*;

public class Main {
	
	private static ManagementSystem ms=new ManagementSystem();
	
	static Scanner my=new Scanner(System.in);

	public static void main(String[]args) {
		
		while(true)
		{
            System.out.println("1. Add Student\n2. Add Course\n3. Enroll\n4. Show Student\n5. Exit");

			System.out.println("Enter your Choice");
			int ch=Integer.parseInt(my.nextLine());
			
			try{
				
				if(ch==1)
				{
					System.out.println("ID:");
					int id=Integer.parseInt(my.nextLine());
					
					System.out.println("Name:");
					String name=my.nextLine();
					
					ms.addStudent(new Student(id,name));
				}
				
				else if(ch==2)
				{
					System.out.println("CID:");
					String cid=my.nextLine();
					
					System.out.println("CName:");
					String cname=my.nextLine();
					
					ms.addCourse(new Course(cid,cname));
				}
				
				else if(ch==3)
				{
					System.out.println("SID");
					int sid=Integer.parseInt(my.nextLine());
					
					System.out.println("CID:");
					String cid=my.nextLine();
					
					ms.enrollStudentInCourse(sid,cid);
				}
				
				else if(ch==4)
				{
					  System.out.print("SID: "); 
					  int sid = Integer.parseInt(my.nextLine());
					  
	                  System.out.println(ms.getStudent(sid));
				}
				
				else if(ch==5)
					return;
			}//try
			
			catch(Exception e)
			{
				System.out.println(e.getMessage());
			}
		}
		

	}

}
