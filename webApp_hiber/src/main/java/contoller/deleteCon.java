package contoller;

import java.io.IOException;
import java.sql.SQLException;

import entity.entityDetails;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/deleteTag")
public class deleteCon extends HttpServlet
{
	entityDetails edd=new entityDetails();
	public void doGet(HttpServletRequest req,HttpServletResponse res) throws IOException
	{
		int no=Integer.parseInt(req.getParameter("phoneNo"));
		
				
	   
	}
}

