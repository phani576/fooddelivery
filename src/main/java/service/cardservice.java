package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import models.cards;

public class cardservice {
	public Connection conn;

	public cardservice(Connection conn) {
		super();
		this.conn = conn;
	}
	public boolean addcarddetails(cards c) {
		boolean f=false;
		try {
			String sql="insert into cards(src,alt,title,description,price,button1,button2)values(?,?,?,?,?,?,?)";
			PreparedStatement pmst=conn.prepareStatement(sql);
			pmst.setString(1, c.getSrc());
			pmst.setString(2, c.getAlt());
			pmst.setString(3, c.getTitle());
			pmst.setString(4, c.getDescription());
			pmst.setInt(5, c.getPrice());
			pmst.setString(6, c.getButton1());
			pmst.setString(7, c.getButton2());
			int i=pmst.executeUpdate();
			if(i>0) {
				f=true;
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return f;
	}
	public List<cards> getallcarddetails(){
		List<cards> ll=new ArrayList<cards>();
		cards c=null;
		try {
			String sql="select * from cards";
			PreparedStatement pmst=conn.prepareStatement(sql);
			ResultSet rs=pmst.executeQuery();
			while(rs.next()) {
				c=new cards();
				c.setSrc(rs.getString(1));
				c.setAlt(rs.getString(2));
				c.setTitle(rs.getString(3));
				c.setDescription(rs.getString(4));
				c.setPrice(rs.getInt(5));
				c.setButton1(rs.getString(6));
				c.setButton2(rs.getString(7));
				ll.add(c);
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return ll;
	}
	public boolean deletecard(int id){
		boolean f=false;
		try {
			String sql="delete from cards where id=?";
			PreparedStatement pmst=conn.prepareStatement(sql);
			pmst.setInt(1, id);
			int i=pmst.executeUpdate();
			if(i==0) {
				f=true;
			}
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return f;
		
	}
	public cards getsinglecarddetail(int id) {
		
		cards c=null;
		try {
			String sql="select * from cards where id=?";
			PreparedStatement pmst=conn.prepareStatement(sql);
			pmst.setInt(0, id);
			ResultSet rs=pmst.executeQuery();
			while(rs.next()) {
				c=new cards();
				c.setSrc(rs.getString(1));
				c.setAlt(rs.getString(2));
				c.setTitle(rs.getString(3));
				c.setDescription(rs.getString(4));
				c.setPrice(rs.getInt(5));
				c.setButton1(rs.getString(6));
				c.setButton2(rs.getString(7));
				
				
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return c;
		
	}
	public boolean update(cards c, int id) {
		boolean f=false;
		try {
			String sql="update cards set src=?,alt=?,title=?,description=?,price=?,button1=?,button2=? where id=?";
			PreparedStatement pmst=conn.prepareStatement(sql);
			pmst.setString(1, c.getSrc());
			pmst.setString(2, c.getAlt());
			pmst.setString(3, c.getTitle());
			pmst.setString(4, c.getDescription());
			pmst.setInt(5, c.getPrice());
			pmst.setString(6, c.getButton1());
			pmst.setString(7, c.getButton2());
			pmst.setInt(8, c.getId());
			
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return f;
		
	}

}
