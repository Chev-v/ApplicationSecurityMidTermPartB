package midterm.xd.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import midterm.xd.model.midtermmodel;

import java.io.IOException;



@WebServlet("/midtermservlet")
public class midtermservlet extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    public midtermservlet() {
        super();
    }

    
    //Transfer the raw data into a string value. 
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
	    String FullName = request.getParameter("FullName");
		String PhoneNumber = request.getParameter("PhoneNumber");
		String Email = request.getParameter("email");
		String DOA = request.getParameter("DOA");
		String Salary = request.getParameter("Salary");
		
		
		//set the data using our setter from the model package/class.
		midtermmodel applicant = new midtermmodel();
	    applicant.setFullName(FullName);
	    applicant.setPhoneNumber(PhoneNumber);
	    applicant.setEmail(Email);
	    applicant.setDOA(DOA);
	    applicant.setSalary(Salary);
		
	    //print out the mapped data to the user or in the real world case, send it to the database. 
		System.out.println("Applicant Form Completed");
		System.out.println("Full Name: " + applicant.getFullName());
		System.out.println("Phone #: " + applicant.getPhoneNumber());
		System.out.println("Email: " + applicant.getEmail());
		System.out.println("Date Of avaliablity: " + applicant.getDOA());
		System.out.println("Salary: " + applicant.getSalary());
		
	}

}
