package service;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import models.registration;

public class loginservice {
	public Connection conn;

	public loginservice(Connection conn) {
		super();
		this.conn = conn;
	}
	public boolean login(registration r) {
		boolean f=false;
		try {
			String sql="select * from registration where email=? && password=?";
			PreparedStatement pmst=conn.prepareStatement(sql);
			pmst.setString(1, r.getEmail());
			pmst.setString(2, r.getPassword());
			ResultSet rs=pmst.executeQuery();
			if(rs.next()) {
				f=true;
			}
		} catch (Exception e) {
			// TODO: handle exception
			e.printStackTrace();
		}
		return f;
	}

}
