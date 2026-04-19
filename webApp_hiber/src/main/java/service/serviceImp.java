package service;

import java.sql.Connection;
import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

import entity.entityDetails;

public class serviceImp implements serviceDetails
{
	
	@Override
	public String save(entityDetails ed) 
	{
		entityDetails edd=new entityDetails("amritha","abc@gmail.com",960532700);
		Configuration con=new Configuration().configure("New.cfg.xml").addAnnotatedClass(entityDetails.class);
		SessionFactory sf=con.buildSessionFactory();
		Session sess=sf.openSession();
		Transaction tr=sess.beginTransaction();
		sess.save(edd);
		tr.commit();
		sess.close();
		sf.close();
	 
		return null;
	}

	@Override
	public List<entityDetails> getDetails() {
		
		return null;
	}
	
	public void deleteStudent(int phoneno)
	{
		entityDetails edd=new entityDetails("amritha","abc@gmail.com",960532700);
		Configuration con=new Configuration().configure("New.cfg.xml").addAnnotatedClass(entityDetails.class);
		SessionFactory sf=con.buildSessionFactory();
		Session sess=sf.openSession();
		Transaction tr=sess.beginTransaction();
		
		Query delt= sess.createQuery("delete from entityDetails where phoneNo=:phoneno");
		delt.setParameter("phoneNo",phoneno);
        delt.executeUpdate();
		sess.save(edd);
		tr.commit();
		sess.close();
		sf.close();
		
	}
}
