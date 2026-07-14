package test.Insert_Example;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.*;
import java.sql.*;
import javax.sql.*;
import javax.naming.*;
import java.text.*;

/**
 * Servlet implementation class JNDIInsertExample
 */
@WebServlet("/InsertStudents")
public class JNDIInsertExample extends HttpServlet {
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public JNDIInsertExample() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		response.getWriter().append("Served at: ").append(request.getContextPath());
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		Connection con=null;
		try {
			InitialContext ctx=new InitialContext();
			DataSource ds=(DataSource)ctx.lookup("java:/comp/env/jdbc/MyDataBase");
			con=ds.getConnection();
			
			PreparedStatement ps=con.prepareStatement("""
					insert into student_info
					(first_name,last_name,phone_number,
					department,join_date)
					values (?,?,?,?,?);
						""");
			
			ps.setString(1,request.getParameter("fname"));
			ps.setString(2,request.getParameter("lname"));
			ps.setString(3,request.getParameter("phno"));
			ps.setString(4,request.getParameter("dept"));
			
			SimpleDateFormat sdate= new SimpleDateFormat("yyyy-mm-dd");
			java.util.Date u=sdate.parse(request.getParameter("JDate"));
			java.sql.Date s1date=new java.sql.Date(u.getTime());
			ps.setDate(5, s1date);
			
			int n=ps.executeUpdate();
			
			response.setContentType("text/html");
			PrintWriter out=response.getWriter();
			
			out.println("<h1>"+n+"row Affected</h1>");

		}
		catch(SQLException | NamingException | ParseException se) {
			System.out.println(se);
		}
		
		//doGet(request, response);
	}

}
