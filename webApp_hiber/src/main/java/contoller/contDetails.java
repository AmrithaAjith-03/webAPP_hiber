package contoller;

import java.io.IOException;
import java.io.PrintWriter;

import entity.entityDetails;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import service.serviceDetails;
import service.serviceImp;

@WebServlet("/control")
public class contDetails extends HttpServlet
{
	
	public void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException
	{
		String name= req.getParameter("name");
		String email=req.getParameter("email");
		int phone_no=Integer.parseInt(req.getParameter("phoneNo"));
		
		entityDetails ed = new entityDetails(name, email, phone_no);
		serviceDetails service = new serviceImp();
		String result = service.save(ed);
		
		PrintWriter wr=res.getWriter();
		wr.print("Name =" +name +"," +"Email= "+email +","+"Phone_num = "+phone_no);
	}
}
